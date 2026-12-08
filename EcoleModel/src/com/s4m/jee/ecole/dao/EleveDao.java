package com.s4m.jee.ecole.dao;


import java.sql.ResultSet;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;

import com.s4m.jee.ecole.beans.Eleve;
import com.s4m.jee.ecole.utils.ActionCode;
import com.s4m.jee.ecole.utils.DBAction;
import com.s4m.jee.ecole.wrappers.EleveLstWrap;
import com.s4m.jee.ecole.wrappers.EleveWrap;


/**
 * 
 * @author User S4M
 * 
 * @version v0.1
 * 
 * L'élève Dao : Data Access Object
 */
public class EleveDao {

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
		Eleve elevtmp = new Eleve();
		ResultSet rs = null;
		EleveWrap elvMaptmp = new EleveWrap();
		elvMaptmp.setCodeaction(ActionCode.SUCCESS_RESULT);// trouvé
		DBAction.DBConnexion();

		// Se connecter à la BD DBAction.DBConnexion(); // ecrire requete
		String requete = "Select * from Eleve where num = \'" + numToFind + "\'"; // recupérer un statment + executer //
																					// une
		// requete
		try {
			rs = DBAction.getStm().executeQuery(requete);

			if (rs.next()) { // elevtmp.setNum(numToFind);
				elevtmp.setNum(rs.getString(1));
				elevtmp.setNo(rs.getInt(2));
				elevtmp.setNom(rs.getString(3));
				elevtmp.setAge(rs.getInt(4));
				elevtmp.setAdresse(rs.getString(5));
				elvMaptmp.setElv(elevtmp);
				if (!rs.isClosed()) {
					rs.close();
				}
			} else {
				elvMaptmp.setCodeaction(ActionCode.EMPTY_RESULT); // le code -1 est relatif à une execution correcte mais à un eleve non //							// existant
			}
		} catch (SQLException ex1) {
			elvMaptmp.setCodeaction(ActionCode.SERVER_ERROR);// une erreur SQL
			ex1.printStackTrace();
		} 
		catch (Exception ex2) {
			elvMaptmp.setCodeaction(ActionCode.GENERAL_ERROR);// une erreur SQL
			ex2.printStackTrace();
		}
		// récupérer le résultat // vérifier que le nombre d'uplet = 1
		return elvMaptmp;
	}

	/***
	 * 
	 * @param nomEleve
	 * 
	 * @return un nombre d'élément = 0 ( "nom d'élève" non existant) un nombre
	 *         d'élèment = 1 et un age = -1 du premier objet de la liste retourée
	 *         dans le cas d'une erreur SQL [Cette partie devrait être développée
	 *         plus en détail] sinon la liste des élève correpondant au nom
	 *         recherché
	 */
	public static EleveLstWrap getElevesByNom(String nomEleve) {
		ArrayList<Eleve> lstelevtmp = new ArrayList<Eleve>();
		ResultSet rs = null;
		Eleve elevtmp = new Eleve();
		EleveLstWrap elvWp = new EleveLstWrap();

		// Se connecter à la BD
		DBAction.DBConnexion();
		// ecrire requete
		String requete = "Select * from Eleve where nomEleve = " + nomEleve;
		// recupérer un statment + executer une requete
		try {
			rs = DBAction.getStm().executeQuery(requete);
			while (rs.next()) {
				elevtmp.setNum(rs.getString(1));
				elevtmp.setNo(rs.getInt(2));
				elevtmp.setNom(rs.getString(3));
				elevtmp.setAge(rs.getInt(4));
				elevtmp.setAdresse(rs.getString(5));
				lstelevtmp.add(elevtmp);
			}
			if (!rs.isClosed()) {
				rs.close();
			}
			if (lstelevtmp.size() == 0) {
				elvWp.setCodeaction(ActionCode.EMPTY_RESULT);
			} else {
				elvWp.setCodeaction(ActionCode.SUCCESS_RESULT);
				elvWp.setLstelv(lstelevtmp);
			}
		} catch (SQLException exsql) {
			elvWp.setCodeaction(ActionCode.SERVER_ERROR);
		} catch (Exception exgeneral) {
			elvWp.setCodeaction(ActionCode.GENERAL_ERROR);
		}
		// Fermeture de la connexion
		DBAction.DBClose();

		return elvWp;
	}

	/**
	 * Récupérer les élèves par leurs numéro de chambre ;
	 * 
	 * @param no_ch : numéro de chambre
	 * @return : une liste d'élèves retrouvés sinon null
	 */
	public static EleveLstWrap getEleveByNo(int no) {
		// Création de ma liste d'élève partageant la même chambre
		ArrayList<Eleve> listEleveNo = new ArrayList<Eleve>();
		EleveLstWrap elvWp = new EleveLstWrap();

		String req = "SELECT num, no, nom, age, adresse FROM eleve where no = " + no + " ";
		// Connexion
		try {
			DBAction.DBConnexion();// System.out.println(req);
			// exécution de la requête et init
			DBAction.setRes(DBAction.getStm().executeQuery(req));

			// Creation de l'objet eleveTemp à travers le ResultSet BD
			while (DBAction.getRes().next()) {
				Eleve elevTemp = new Eleve();
				// Creation de l'objet eleveTemp à travers le ResultSet BD
				elevTemp.setNum(DBAction.getRes().getString(1));
				elevTemp.setNo(DBAction.getRes().getInt(2));
				elevTemp.setNom(DBAction.getRes().getString(3));
				elevTemp.setAge(DBAction.getRes().getInt(4));
				elevTemp.setAdresse(DBAction.getRes().getString(5));
				listEleveNo.add(elevTemp);
				// i = i + 1;
			}
			if (listEleveNo.size() == 0) {
				elvWp.setCodeaction(ActionCode.EMPTY_RESULT);
			} else {
				elvWp.setCodeaction(ActionCode.SUCCESS_RESULT);
				elvWp.setLstelv(listEleveNo);
			}
		} catch (SQLException exsql) {
			elvWp.setCodeaction(ActionCode.SERVER_ERROR);
		} catch (Exception exgeneral) {
			elvWp.setCodeaction(ActionCode.GENERAL_ERROR);
		}
		// Fermeture de la connexion
		DBAction.DBClose();

		return elvWp;

	}

	/**
	 * Supprimer un élève par son numéro
	 * 
	 * @param num : numéro de l'élève à supprimer
	 * @return : 1 si l'élève a été retrouvé et surpprimé, sinon -1 oubien le code
	 *         d'érreur s'il y a eu une erreur à l'échelle de la BD
	 */
	public static int deleteEleveBynum(String num) {
		int result = -1;
		// 1: connexion à la BD
		DBAction.DBConnexion();
		// 2: préparer ma requpete de suppression
		String req = "DELETE FROM eleve WHERE num = '" + num + "' ";
		try {
			result = DBAction.getStm().executeUpdate(req);
			System.out.println("Requete executée");
		} catch (SQLException ex) {
			result = ActionCode.SERVER_ERROR;
			System.out.println(ex.getMessage());
		}
		System.out.println("[" + req + "] Suppression : Valeur de result = " + result);
		DBAction.DBClose();
		return result;
	}

	/**
	 * Mettre à jour l’adresse d’un élève identifié par son numéro
	 * 
	 * @param num        : le numéro de l'élève
	 * @param newAdresse : la nouvelle adresse à mettre à jour
	 * @return 1 si mise à jour oubien 0 si rien n'a été mis à jour sinon
	 *         -code_erreur s'il y a eu une erreur à l'échelle de la BD
	 */
	public static int updateEleveAdresseBynum(String num, String newAdresse) {
		int result = -1;
		DBAction.DBConnexion();
		String req = "UPDATE eleve SET adresse = '" + newAdresse + "' WHERE num ='" + num + "' ";
		try {
			result = DBAction.getStm().executeUpdate(req);
		} catch (SQLException e) {
			result = -1;
		}
		System.out.println("Requete executee");
		DBAction.DBClose();
		return result;
	}

	/**
	 * Mettre à jour le numéro de chambre d’un élève identifié par son numéro
	 * 
	 * @param num   : le numéro de l'élève
	 * @param newNo : la nouvelle chambre
	 * @return 1 si mise à jour oubien 0 si elève non retrouvé code d'érreur s'il y
	 *         a eu une erreur à l'échelle de la BD : -1 : 501 -2 : 505 -3 : 404
	 * 
	 */
	public static int updateEleveNumChambreBynum(String num, int newNo) {
		int result = -1;
		DBAction.DBConnexion();

		String req = "UPDATE eleve SET no = " + newNo + " WHERE num ='" + num + "' ";
		try {
			result = DBAction.getStm().executeUpdate(req);
			System.out.println("Requete executee");
		} catch (SQLException ex0) {
			result = -1;
			// il est possible de retrouver l'erreur exacte et de faire du switch case
			int code = ex0.getErrorCode();
			switch (code) {
			case 1002:
				break;
			}
		} catch (Exception ex1) {
			result = ActionCode.GENERAL_ERROR;
		}
		DBAction.DBClose();
		return result;
	}

	/**
	 * Ajouter un nouvel élève
	 * 
	 * @param new_eleve : le nouvel elève à jouter
	 * @return 1 si ajout 0 sinon oubien le code d'érreur s'il y a eu une erreur à
	 *         l'échelle de la Base de données
	 */
	public static int addEleve(Eleve new_eleve) {
		int result = -1;
		DBAction.DBConnexion();

		String req = "INSERT INTO eleve (num, no, nom, age, adresse)" + " VALUES ('" + new_eleve.getNum();
		if (new_eleve.getNo() == 0) {
			req += "',NULL,'";
		} else {
			req += "'," + new_eleve.getNo() + ",'";
		}
		req += new_eleve.getNom() + "'," + new_eleve.getAge() + ",'" + new_eleve.getAdresse() + "') ";

		try {
			result = DBAction.getStm().executeUpdate(req);
		} catch (SQLException ex) {
			if (ex.getErrorCode() == 1062) {// la clé existe déjà
				result = ActionCode.GENERAL_ERROR;
			} else {
				result = ActionCode.SERVER_ERROR;
			}
			System.out.println(ex.getMessage());
		}
		DBAction.DBClose();
		return result;
	}

	/**
	 * Récupérer un ensemble d’élève qui ont la même date de naissance
	 * 
	 * @param d : date de naissance
	 * @return EleveWrap avec liste des élève et codeacton = 1 avec liste des élève
	 *         à nulle et codeaction = 0 sinon si erreur sql = -1
	 * 
	 */
	public static EleveLstWrap getLstElevesByDateNaissance(int anneeNaissance) {
		ArrayList<Eleve> listEleveAnneeNaissance = new ArrayList<Eleve>();
		EleveLstWrap elvWp = new EleveLstWrap();
		// on recupere l'année en cours
		Calendar c = Calendar.getInstance();
		int year = c.get(Calendar.YEAR);

		// Variable à passer en paramètre dans la requête pour avoir les éléves d'une
		// tranche d'age:
		// Je fais la différence entre l'année en cours et l'année passée en paramètre
		// de la fonction.
		int anneeNaissanceEleves = year - anneeNaissance;
		String req = "SELECT num, no, nom, age, adresse FROM eleve WHERE age =" + anneeNaissanceEleves + " ";
		// Connexion
		DBAction.DBConnexion();
		// exécution de la requête et init
		try {
			DBAction.setRes(DBAction.getStm().executeQuery(req));
			while (DBAction.getRes().next()) {
				// int i = 0;
				// Instanciation de mon objet Eleve
				Eleve elevTemp = new Eleve();
				// Creation de l'objet eleveTemp à travers le ResultSet BD
				elevTemp.setNum(DBAction.getRes().getString(1));
				elevTemp.setNo(DBAction.getRes().getInt(2));
				elevTemp.setNom(DBAction.getRes().getString(3));
				elevTemp.setAge(DBAction.getRes().getInt(4));
				elevTemp.setAdresse(DBAction.getRes().getString(5));
				listEleveAnneeNaissance.add(elevTemp);
				// i = i + 1;
			}
			if (listEleveAnneeNaissance.size() == 0) {
				elvWp.setCodeaction(ActionCode.EMPTY_RESULT);
			} else {
				elvWp.setCodeaction(ActionCode.SUCCESS_RESULT);
				elvWp.setLstelv(listEleveAnneeNaissance);
			}
		} catch (SQLException exsql) {
			elvWp.setCodeaction(ActionCode.SERVER_ERROR);
		} catch (Exception exgeneral) {
			elvWp.setCodeaction(ActionCode.GENERAL_ERROR);
		}
		// Fermeture de la connexion
		DBAction.DBClose();

		return elvWp;
	}

	/**
	 * Récupérer la liste de tout les élèves
	 * 
	 * @return la liste de tout les élèves
	 */
	public static EleveLstWrap getAllEleves() {
		ArrayList<Eleve> listEleve = new ArrayList<Eleve>();
		EleveLstWrap elvWp = new EleveLstWrap();
		String req = "SELECT num, no, nom, age, adresse FROM eleve ";
		// Connexion
		DBAction.DBConnexion();
		// exécution de la requête et init
		try {
			DBAction.setRes(DBAction.getStm().executeQuery(req));
			while (DBAction.getRes().next()) {
				// int i = 0;
				// Instanciation de mon objet Eleve
				Eleve elevTemp = new Eleve();
				// Creation de l'objet eleveTemp à travers le ResultSet BD
				elevTemp.setNum(DBAction.getRes().getString(1));
				elevTemp.setNo(DBAction.getRes().getInt(2));
				elevTemp.setNom(DBAction.getRes().getString(3));
				elevTemp.setAge(DBAction.getRes().getInt(4));
				elevTemp.setAdresse(DBAction.getRes().getString(5));
				listEleve.add(elevTemp);
				// i = i + 1;
			}

			if (listEleve.size() == 0) {
				elvWp.setCodeaction(ActionCode.EMPTY_RESULT);
			} else {
				elvWp.setCodeaction(ActionCode.SUCCESS_RESULT);
				elvWp.setLstelv(listEleve);
			}
		} catch (SQLException exsql) {
			elvWp.setCodeaction(ActionCode.SERVER_ERROR);
		} catch (Exception exgeneral) {
			elvWp.setCodeaction(ActionCode.GENERAL_ERROR);
		}
		// Fermeture de la connexion
		DBAction.DBClose();

		return elvWp;
	}
}