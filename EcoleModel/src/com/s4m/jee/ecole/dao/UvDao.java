package com.s4m.jee.ecole.dao;

import java.sql.ResultSet;
import java.sql.SQLException;

import com.s4m.jee.ecole.beans.Uv;
import com.s4m.jee.ecole.utils.ActionCode;
import com.s4m.jee.ecole.utils.DBHelper;
import com.s4m.jee.ecole.utils.DBHelper.QueryResult;
import com.s4m.jee.ecole.wrappers.UvLstWrap;
import com.s4m.jee.ecole.wrappers.UvWrap;

/**
 * Uv Dao : Data Access Object (partie OPTIONNELLE du rendu)
 * 
 * Table UV (CODE, NBH, COORD) : CODE = clé primaire, NBH = nombre d'heures,
 * COORD = coordonnées. Mêmes conventions de retour que EleveDao.
 */
public class UvDao {

	private static final String COLS = "code, nbh, coord";

	private static Uv mapUv(ResultSet rs) throws SQLException {
		return new Uv(rs.getString("code"), rs.getInt("nbh"), rs.getString("coord"));
	}

	private static UvLstWrap toListWrap(QueryResult<Uv> r) {
		UvLstWrap w = new UvLstWrap();
		w.setCodeaction(r.code);
		if (r.code == ActionCode.SUCCESS_RESULT) {
			w.setLstuv(r.rows);
		}
		return w;
	}

	/** Récupérer une UV par son code : {Uv, 1} / {null, 0} / {null, -1|-2} */
	public static UvWrap getUvByCode(String code) {
		QueryResult<Uv> r = DBHelper.query("SELECT " + COLS + " FROM uv WHERE code = ?", UvDao::mapUv, code);
		UvWrap w = new UvWrap();
		w.setCodeaction(r.code);
		if (r.code == ActionCode.SUCCESS_RESULT) {
			w.setUv(r.rows.get(0));
		}
		return w;
	}

	/** Supprimer une UV par son code : 1 supprimée, 0 inexistante, -1 erreur SQL */
	public static int deleteUvByCode(String code) {
		return DBHelper.update("DELETE FROM uv WHERE code = ?", code);
	}

	/** Mettre à jour le nombre d'heures d'une UV identifiée par son code */
	public static int updateUvNbhByCode(String code, int newNbh) {
		return DBHelper.update("UPDATE uv SET nbh = ? WHERE code = ?", newNbh, code);
	}

	/** Mettre à jour les coordonnées d'une UV identifiée par son code */
	public static int updateUvCoordByCode(String code, String newCoord) {
		return DBHelper.update("UPDATE uv SET coord = ? WHERE code = ?", newCoord, code);
	}

	/**
	 * Ajouter une UV (non demandé par la spécification mais nécessaire pour
	 * alimenter la table, notamment dans les tests)
	 * 
	 * @return 1 ajout, -2 si le code existe déjà, -1 erreur SQL
	 */
	public static int addUv(Uv uv) {
		return DBHelper.update("INSERT INTO uv (code, nbh, coord) VALUES (?, ?, ?)", uv.getCode(), uv.getNbh(),
				uv.getCoord());
	}

	/** Récupérer la liste de toutes les UV */
	public static UvLstWrap getAllUvs() {
		return toListWrap(DBHelper.query("SELECT " + COLS + " FROM uv", UvDao::mapUv));
	}

	/** Récupérer la liste des UV ayant un nombre d'heures strictement supérieur à nbh */
	public static UvLstWrap getUvsNbhSup(int nbh) {
		return toListWrap(DBHelper.query("SELECT " + COLS + " FROM uv WHERE nbh > ?", UvDao::mapUv, nbh));
	}
}
