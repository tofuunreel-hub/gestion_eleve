package com.s4m.jee.ecole.dao;

import java.sql.ResultSet;
import java.sql.SQLException;

import com.s4m.jee.ecole.beans.Chambre;
import com.s4m.jee.ecole.utils.ActionCode;
import com.s4m.jee.ecole.utils.DBHelper;
import com.s4m.jee.ecole.utils.DBHelper.QueryResult;
import com.s4m.jee.ecole.wrappers.ChambreLstWrap;
import com.s4m.jee.ecole.wrappers.ChambreWrap;

/**
 * Chambre Dao : Data Access Object
 * 
 * Table CHAMBRE (NO, NUM, PRIX) : NO = clé primaire (numéro de chambre), NUM =
 * numéro de l'élève occupant (NULL si la chambre est libre).
 * Mêmes conventions de retour que EleveDao.
 */
public class ChambreDao {

	private static final String COLS = "no, num, prix";

	private static Chambre mapChambre(ResultSet rs) throws SQLException {
		return new Chambre(rs.getString("num"), rs.getInt("no"), rs.getDouble("prix"));
	}

	private static ChambreLstWrap toListWrap(QueryResult<Chambre> r) {
		ChambreLstWrap w = new ChambreLstWrap();
		w.setCodeaction(r.code);
		if (r.code == ActionCode.SUCCESS_RESULT) {
			w.setLstchambre(r.rows);
		}
		return w;
	}

	private static ChambreWrap toWrap(QueryResult<Chambre> r) {
		ChambreWrap w = new ChambreWrap();
		w.setCodeaction(r.code);
		if (r.code == ActionCode.SUCCESS_RESULT) {
			w.setChambre(r.rows.get(0));
		}
		return w;
	}

	/** Récupérer une chambre par son no : {Chambre, 1} / {null, 0} / {null, -1|-2} */
	public static ChambreWrap getChambreByNo(int no) {
		return toWrap(DBHelper.query("SELECT " + COLS + " FROM chambre WHERE no = ?", ChambreDao::mapChambre, no));
	}

	/** Récupérer une chambre par le numéro de son occupant (élève) */
	public static ChambreWrap getChambreByOccupant(String numEleve) {
		return toWrap(
				DBHelper.query("SELECT " + COLS + " FROM chambre WHERE num = ?", ChambreDao::mapChambre, numEleve));
	}

	/**
	 * Supprimer une chambre par son no
	 * 
	 * @return 1 supprimée, 0 inexistante, -1 erreur SQL (ex : chambre encore
	 *         référencée par un élève)
	 */
	public static int deleteChambreByNo(int no) {
		return DBHelper.update("DELETE FROM chambre WHERE no = ?", no);
	}

	/**
	 * Mettre à jour l'occupant d'une chambre : l'élève identifié par son numéro
	 * devient l'occupant de la chambre identifiée par son no (numEleve null ou vide
	 * = libérer la chambre).
	 * 
	 * @return 1 mise à jour, 0 chambre inexistante, -1 erreur SQL (ex : élève
	 *         inexistant)
	 */
	public static int updateChambreOccupant(String numEleve, int no) {
		String occupant = (numEleve == null || numEleve.isEmpty()) ? null : numEleve;
		return DBHelper.update("UPDATE chambre SET num = ? WHERE no = ?", occupant, no);
	}

	/** Mettre à jour le prix d'une chambre identifiée par son no */
	public static int updateChambrePrix(int no, double newPrix) {
		return DBHelper.update("UPDATE chambre SET prix = ? WHERE no = ?", newPrix, no);
	}

	/**
	 * Ajouter une nouvelle chambre (num null ou vide = chambre libre)
	 * 
	 * @return 1 ajout, -2 si le no existe déjà, -1 erreur SQL
	 */
	public static int addChambre(Chambre c) {
		String occupant = (c.getNum() == null || c.getNum().isEmpty()) ? null : c.getNum();
		return DBHelper.update("INSERT INTO chambre (no, num, prix) VALUES (?, ?, ?)", c.getNo(), occupant,
				c.getPrix());
	}

	/** Récupérer l'ensemble des chambres dont le prix est strictement supérieur à prix */
	public static ChambreLstWrap getChambresPrixSup(double prix) {
		return toListWrap(DBHelper.query("SELECT " + COLS + " FROM chambre WHERE prix > ?", ChambreDao::mapChambre,
				prix));
	}

	/** Récupérer la liste de toutes les chambres */
	public static ChambreLstWrap getAllChambres() {
		return toListWrap(DBHelper.query("SELECT " + COLS + " FROM chambre", ChambreDao::mapChambre));
	}

	/** Récupérer la liste de toutes les chambres non occupées (num NULL ou vide) */
	public static ChambreLstWrap getChambresNonOccupees() {
		return toListWrap(DBHelper.query(
				"SELECT " + COLS + " FROM chambre WHERE num IS NULL OR num = ''", ChambreDao::mapChambre));
	}
}
