package com.s4m.jee.ecole.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Calendar;

import com.s4m.jee.ecole.beans.Eleve;
import com.s4m.jee.ecole.utils.ActionCode;
import com.s4m.jee.ecole.utils.DBHelper;
import com.s4m.jee.ecole.utils.DBHelper.QueryResult;
import com.s4m.jee.ecole.wrappers.EleveLstWrap;
import com.s4m.jee.ecole.wrappers.EleveWrap;

/**
 * 
 * @author User S4M
 * 
 * @version v0.2
 * 
 * L'élève Dao : Data Access Object
 * 
 * Table ELEVE (NUM, NO, NOM, AGE, ADRESSE) : NUM = clé primaire, NO = numéro de
 * la chambre occupée (NULL si aucune).
 * 
 * Conventions de retour (identiques pour tous les DAO) :
 * - méthodes "get" : un wrapper {objet(s), codeaction} avec codeaction = 1 trouvé,
 *   0 non trouvé, -1 erreur SQL, -2 autre erreur ;
 * - méthodes "add/update/delete" : nombre de lignes touchées (1 = OK, 0 = rien
 *   trouvé), -1 erreur SQL, -2 clé déjà existante / autre erreur.
 */
public class EleveDao {

	private static final String COLS = "num, no, nom, age, adresse";

	/** Transforme la ligne courante du ResultSet en Eleve. */
	private static Eleve mapEleve(ResultSet rs) throws SQLException {
		try {
	        System.out.println("Lecture de l'élève en base : " + rs.getString("num"));
	        return new Eleve(rs.getString("num"), rs.getInt("no"), rs.getString("nom"), rs.getInt("age"), rs.getString("adresse"));
	    } catch (SQLException e) {
	        System.err.println("Erreur SQL lors du mapping de l'élève : " + e.getMessage());
	        throw e; // On relance l'erreur pour voir ce qui bloque
	    }
	}

	/** Construit un EleveLstWrap à partir du résultat d'une requête. */
	private static EleveLstWrap toListWrap(QueryResult<Eleve> r) {
		EleveLstWrap w = new EleveLstWrap();
		w.setCodeaction(r.code);
		if (r.code == ActionCode.SUCCESS_RESULT) {
			w.setLstelv(r.rows);
		}
		return w;
	}

	/**
	 * 
	 * @param numToFind : le numéro de l'élève à charger dans la BD
	 * @return : Objet de mapping (wrapper) {Eleve, CodeAction} si Eleve retrouvé :
	 *         (l'objet Eleve, CodeAction = 1) si Eleve non retrouvé : (null,
	 *         CodeAction = 0) si Exception SQL : (null, CodeAction = -1) si autre
	 *         Exception : (null, CodeAction = -2)
	 * 
	 */
	public static EleveWrap getEleveByNum(String numToFind) {
		QueryResult<Eleve> r = DBHelper.query("SELECT " + COLS + " FROM eleve WHERE num = ?", EleveDao::mapEleve,
				numToFind);
		EleveWrap w = new EleveWrap();
		w.setCodeaction(r.code);
		// On vérifie que le code est SUCCESS, que la liste n'est pas vide et que le premier élément n'est pas null
		if (r.code == ActionCode.SUCCESS_RESULT && r.rows != null && !r.rows.isEmpty() && r.rows.get(0) != null) {
			w.setElv(r.rows.get(0));
		} else {
	        // Si l'élève est null ou introuvable malgré le code 1, on force le code à EMPTY_RESULT
	        w.setCodeaction(ActionCode.EMPTY_RESULT); 
	    }
		return w;
	}

	/***
	 * Récupérer les élèves par leur nom (égalité exacte).
	 * 
	 * @param nomEleve
	 * 
	 * @return wrapper {liste, codeaction} : codeaction = 1 + liste des élèves
	 *         portant ce nom ; 0 + liste null si aucun ; -1 erreur SQL ; -2 autre
	 *         erreur.
	 */
	public static EleveLstWrap getElevesByNom(String nomEleve) {
		return toListWrap(
				DBHelper.query("SELECT " + COLS + " FROM eleve WHERE nom = ?", EleveDao::mapEleve, nomEleve));
	}

	/**
	 * Récupérer les élèves par leur numéro de chambre ;
	 * 
	 * @param no : numéro de chambre
	 * @return : wrapper {liste d'élèves, codeaction} (1 trouvés, 0 aucun, -1/-2
	 *         erreur)
	 */
	public static EleveLstWrap getEleveByNo(int no) {
		return toListWrap(DBHelper.query("SELECT " + COLS + " FROM eleve WHERE no = ?", EleveDao::mapEleve, no));
	}

	/**
	 * Supprimer un élève par son numéro
	 * 
	 * @param num : numéro de l'élève à supprimer
	 * @return : 1 si l'élève a été retrouvé et supprimé, 0 s'il n'existe pas, sinon
	 *         le code d'erreur (-1) s'il y a eu une erreur à l'échelle de la BD
	 */
	public static int deleteEleveBynum(String num) {
		return DBHelper.update("DELETE FROM eleve WHERE num = ?", num);
	}

	/**
	 * Mettre à jour l’adresse d’un élève identifié par son numéro
	 * 
	 * @param num        : le numéro de l'élève
	 * @param newAdresse : la nouvelle adresse à mettre à jour
	 * @return 1 si mise à jour ou 0 si rien n'a été mis à jour sinon -1 s'il y a
	 *         eu une erreur à l'échelle de la BD
	 */
	public static int updateEleveAdresseBynum(String num, String newAdresse) {
		return DBHelper.update("UPDATE eleve SET adresse = ? WHERE num = ?", newAdresse, num);
	}

	/**
	 * Mettre à jour le numéro de chambre d’un élève identifié par son numéro
	 * 
	 * @param num   : le numéro de l'élève
	 * @param newNo : la nouvelle chambre (0 = aucune chambre, stocké NULL comme dans
	 *              addEleve)
	 * @return 1 si mise à jour ou 0 si élève non retrouvé, -1 erreur SQL (ex :
	 *         chambre inexistante), -2 autre erreur
	 */
	public static int updateEleveNumChambreBynum(String num, int newNo) {
		Integer no = (newNo == 0) ? null : Integer.valueOf(newNo);
		return DBHelper.update("UPDATE eleve SET no = ? WHERE num = ?", no, num);
	}

	/**
	 * Ajouter un nouvel élève
	 * 
	 * @param new_eleve : le nouvel élève à ajouter (no = 0 → pas de chambre, NULL)
	 * @return 1 si ajout, -2 si le numéro existe déjà, -1 en cas d'erreur SQL
	 */
	public static int addEleve(Eleve new_eleve) {
		Integer no = (new_eleve.getNo() == 0) ? null : Integer.valueOf(new_eleve.getNo());
		return DBHelper.update("INSERT INTO eleve (num, no, nom, age, adresse) VALUES (?, ?, ?, ?, ?)",
				new_eleve.getNum(), no, new_eleve.getNom(), new_eleve.getAge(), new_eleve.getAdresse());
	}

	/**
	 * Récupérer un ensemble d’élèves qui ont le même âge
	 * 
	 * @param age : l'âge recherché
	 * @return wrapper {liste, codeaction} (1 trouvés, 0 aucun, -1/-2 erreur)
	 */
	public static EleveLstWrap getElevesByAge(int age) {
		return toListWrap(DBHelper.query("SELECT " + COLS + " FROM eleve WHERE age = ?", EleveDao::mapEleve, age));
	}

	/**
	 * Variante conservée du squelette : on donne une ANNÉE de naissance, l'âge est
	 * déduit (année en cours - année de naissance) puis on délègue à getElevesByAge.
	 * 
	 * @param anneeNaissance : année de naissance
	 * @return EleveLstWrap avec liste des élèves et codeaction = 1 ; liste null et
	 *         codeaction = 0 sinon ; si erreur sql = -1
	 */
	public static EleveLstWrap getLstElevesByDateNaissance(int anneeNaissance) {
		int year = Calendar.getInstance().get(Calendar.YEAR);
		return getElevesByAge(year - anneeNaissance);
	}

	/**
	 * Récupérer la liste de tous les élèves
	 * 
	 * @return wrapper {liste de tous les élèves, codeaction}
	 */
	public static EleveLstWrap getAllEleves() {
		return toListWrap(DBHelper.query("SELECT " + COLS + " FROM eleve", EleveDao::mapEleve));
	}
}
