package com.s4m.jee.ecole.dao;

import java.sql.ResultSet;
import java.sql.SQLException;

import com.s4m.jee.ecole.beans.Livre;
import com.s4m.jee.ecole.utils.ActionCode;
import com.s4m.jee.ecole.utils.DBHelper;
import com.s4m.jee.ecole.utils.DBHelper.QueryResult;
import com.s4m.jee.ecole.wrappers.LivreLstWrap;
import com.s4m.jee.ecole.wrappers.LivreWrap;

/**
 * Livre Dao : Data Access Object
 * 
 * Table LIVRE (COTE, NUM, TITRE, DATEPRET) : COTE = clé primaire, NUM = numéro de
 * l'élève emprunteur (NULL si le livre est disponible).
 * Mêmes conventions de retour que EleveDao.
 */
public class LivreDao {

	private static final String COLS = "cote, num, titre, datepret";

	private static Livre mapLivre(ResultSet rs) throws SQLException {
	    int datePretInt = 0;
	    // On récupère proprement la date au format SQL
	    java.sql.Date dbDate = rs.getDate("datepret");
	    
	    if (dbDate != null) {
	        // Transforme la date "2026-10-01" en chaîne "20261001" puis en entier
	        String dateStr = dbDate.toString().replace("-", "");
	        datePretInt = Integer.parseInt(dateStr);
	    }
	    
	    return new Livre(rs.getString("cote"), rs.getString("num"), rs.getString("titre"), datePretInt);
	}

	private static LivreLstWrap toListWrap(QueryResult<Livre> r) {
		LivreLstWrap w = new LivreLstWrap();
		w.setCodeaction(r.code);
		if (r.code == ActionCode.SUCCESS_RESULT) {
			w.setLstlivre(r.rows);
		}
		return w;
	}

	/** Récupérer un livre par sa cote : {Livre, 1} / {null, 0} / {null, -1|-2} */
	public static LivreWrap getLivreByCote(String cote) {
		QueryResult<Livre> r = DBHelper.query("SELECT " + COLS + " FROM livre WHERE cote = ?", LivreDao::mapLivre,
				cote);
		LivreWrap w = new LivreWrap();
		w.setCodeaction(r.code);
		if (r.code == ActionCode.SUCCESS_RESULT) {
			w.setLivre(r.rows.get(0));
		}
		return w;
	}

	/** Récupérer la liste des livres prêtés à l'élève identifié par son num */
	public static LivreLstWrap getLivresByEleve(String numEleve) {
		return toListWrap(
				DBHelper.query("SELECT " + COLS + " FROM livre WHERE num = ?", LivreDao::mapLivre, numEleve));
	}

	/** Supprimer un livre par sa cote : 1 supprimé, 0 inexistant, -1 erreur SQL */
	public static int deleteLivreByCote(String cote) {
		return DBHelper.update("DELETE FROM livre WHERE cote = ?", cote);
	}

	/**
	 * Mettre à jour l'emprunteur d'un livre : l'élève identifié par son numéro
	 * devient l'emprunteur du livre identifié par sa cote (numEleve null ou vide =
	 * livre rendu).
	 * 
	 * @return 1 mise à jour, 0 livre inexistant, -1 erreur SQL (ex : élève
	 *         inexistant)
	 */
	public static int updateLivreEmprunteur(String numEleve, String cote) {
		String emprunteur = (numEleve == null || numEleve.isEmpty()) ? null : numEleve;
		return DBHelper.update("UPDATE livre SET num = ? WHERE cote = ?", emprunteur, cote);
	}

	/** Mettre à jour le titre d'un livre identifié par sa cote */
	public static int updateLivreTitre(String cote, String newTitre) {
		return DBHelper.update("UPDATE livre SET titre = ? WHERE cote = ?", newTitre, cote);
	}

	/**
	 * Ajouter un nouveau livre (num null ou vide = disponible)
	 * 
	 * @return 1 ajout, -2 si la cote existe déjà, -1 erreur SQL
	 */
	public static int addLivre(Livre l) {
		String emprunteur = (l.getNum() == null || l.getNum().isEmpty()) ? null : l.getNum();
		
		// Si la date vaut 0, on passe null à la base de données
		Object datePret = (l.getDatepret() == 0) ? null : l.getDatepret();
		
		return DBHelper.update("INSERT INTO livre (cote, num, titre, datepret) VALUES (?, ?, ?, ?)", 
				l.getCote(), emprunteur, l.getTitre(), datePret);
	}

	/** Récupérer l'ensemble des livres disponibles (aucun emprunteur) */
	public static LivreLstWrap getLivresDisponibles() {
		return toListWrap(DBHelper.query("SELECT " + COLS + " FROM livre WHERE num IS NULL OR num = ''",
				LivreDao::mapLivre));
	}

	/** Récupérer la liste de tous les livres */
	public static LivreLstWrap getAllLivres() {
		return toListWrap(DBHelper.query("SELECT " + COLS + " FROM livre", LivreDao::mapLivre));
	}
}
