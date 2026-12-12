package com.s4m.jee.ecole.utils;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;

/**
 * Petit utilitaire commun aux DAO : exécute des requêtes PARAMÉTRÉES
 * (PreparedStatement) en s'appuyant sur la classe de connexion DBAction.
 * Chaque appel ouvre puis referme la connexion.
 *
 * Avantages : plus d'injection SQL, et les apostrophes dans les données
 * (ex. "Rue de l'église") ne cassent plus les requêtes.
 */
public final class DBHelper {

	private DBHelper() {
	}

	// Transforme une ligne du ResultSet en objet métier 
	public interface RowMapper<T> {
		T map(ResultSet rs) throws SQLException;
	}

	// Résultat d'un SELECT : code d'action + lignes trouvées
	public static class QueryResult<T> {
		public final int code;
		public final ArrayList<T> rows;

		QueryResult(int code, ArrayList<T> rows) {
			this.code = code;
			this.rows = rows;
		}
	}

	private static PreparedStatement prepare(String sql, Object... params) throws SQLException {
		PreparedStatement ps = DBAction.getCon().prepareStatement(sql);
		for (int i = 0; i < params.length; i++) {
			if (params[i] == null) {
				ps.setNull(i + 1, Types.NULL);
			} else {
				ps.setObject(i + 1, params[i]);
			}
		}
		return ps;
	}

	/**
	 * Exécute un SELECT.
	 * 
	 * @return code = SUCCESS_RESULT (1) si au moins une ligne, EMPTY_RESULT (0) si
	 *         aucune ligne, SERVER_ERROR (-1) si erreur SQL / connexion,
	 *         GENERAL_ERROR (-2) pour toute autre exception.
	 */
	public static <T> QueryResult<T> query(String sql, RowMapper<T> mapper, Object... params) {
		ArrayList<T> rows = new ArrayList<T>();
		if (DBAction.DBConnexion() != null) {
			return new QueryResult<T>(ActionCode.SERVER_ERROR, null);
		}
		try (PreparedStatement ps = prepare(sql, params); ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				rows.add(mapper.map(rs));
			}
			return new QueryResult<T>(rows.isEmpty() ? ActionCode.EMPTY_RESULT : ActionCode.SUCCESS_RESULT,
					rows.isEmpty() ? null : rows);
		} catch (SQLException ex) {
			System.out.println(ex.getMessage());
			return new QueryResult<T>(ActionCode.SERVER_ERROR, null);
		} catch (Exception ex) {
			ex.printStackTrace();
			return new QueryResult<T>(ActionCode.GENERAL_ERROR, null);
		} finally {
			DBAction.DBClose();
		}
	}

	/**
	 * Exécute un INSERT / UPDATE / DELETE.
	 * 
	 * @return le nombre de lignes touchées (1 = OK, 0 = rien trouvé), sinon
	 *         GENERAL_ERROR (-2) si la clé existe déjà (erreur MySQL 1062),
	 *         SERVER_ERROR (-1) pour toute autre erreur SQL / connexion.
	 */
	public static int update(String sql, Object... params) {
		if (DBAction.DBConnexion() != null) {
			return ActionCode.SERVER_ERROR;
		}
		try (PreparedStatement ps = prepare(sql, params)) {
			return ps.executeUpdate();
		} catch (SQLException ex) {
			System.out.println(ex.getMessage());
			return (ex.getErrorCode() == 1062) ? ActionCode.GENERAL_ERROR : ActionCode.SERVER_ERROR;
		} catch (Exception ex) {
			ex.printStackTrace();
			return ActionCode.GENERAL_ERROR;
		} finally {
			DBAction.DBClose();
		}
	}
}
