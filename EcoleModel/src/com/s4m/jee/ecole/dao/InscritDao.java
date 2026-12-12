package com.s4m.jee.ecole.dao;

import java.sql.ResultSet;
import java.sql.SQLException;

import com.s4m.jee.ecole.beans.Inscrit;
import com.s4m.jee.ecole.utils.ActionCode;
import com.s4m.jee.ecole.utils.DBHelper;
import com.s4m.jee.ecole.utils.DBHelper.QueryResult;
import com.s4m.jee.ecole.wrappers.InscritLstWrap;

/**
 * Inscrit Dao : Data Access Object (partie OPTIONNELLE du rendu)
 * 
 * Table INSCRIT (CODE, NUM, NOTE) : clé primaire composée (CODE, NUM) ; CODE
 * référence UV, NUM référence ELEVE. Mêmes conventions de retour que EleveDao.
 */
public class InscritDao {

	private static final String COLS = "code, num, note";

	private static Inscrit mapInscrit(ResultSet rs) throws SQLException {
		return new Inscrit(rs.getString("num"), rs.getString("code"), rs.getFloat("note"));
	}

	/**
	 * Supprimer l'inscription d'un élève (num) à une UV particulière (code)
	 * 
	 * @return 1 supprimée, 0 inexistante, -1 erreur SQL
	 */
	public static int deleteInscription(String num, String code) {
		return DBHelper.update("DELETE FROM inscrit WHERE num = ? AND code = ?", num, code);
	}

	/** Récupérer toutes les inscriptions à des UV */
	public static InscritLstWrap getAllInscriptions() {
		QueryResult<Inscrit> r = DBHelper.query("SELECT " + COLS + " FROM inscrit", InscritDao::mapInscrit);
		InscritLstWrap w = new InscritLstWrap();
		w.setCodeaction(r.code);
		if (r.code == ActionCode.SUCCESS_RESULT) {
			w.setLstinscrit(r.rows);
		}
		return w;
	}

	/** Mettre à jour la note d'un élève (num) inscrit à une UV particulière (code) */
	public static int updateNoteInscrit(String num, String code, float newNote) {
		return DBHelper.update("UPDATE inscrit SET note = ? WHERE num = ? AND code = ?", newNote, num, code);
	}

	/**
	 * Ajouter une inscription (non demandé par la spécification mais nécessaire
	 * pour alimenter la table, notamment dans les tests)
	 * 
	 * @return 1 ajout, -2 si l'inscription existe déjà, -1 erreur SQL (élève ou UV
	 *         inexistant)
	 */
	public static int addInscrit(Inscrit i) {
		return DBHelper.update("INSERT INTO inscrit (code, num, note) VALUES (?, ?, ?)", i.getCode(), i.getNum(),
				i.getNote());
	}
}
