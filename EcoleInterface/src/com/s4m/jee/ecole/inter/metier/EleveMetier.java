package com.s4m.jee.ecole.inter.metier;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import com.s4m.jee.ecole.beans.Eleve;
import com.s4m.jee.ecole.dao.EleveDao;
import com.s4m.jee.ecole.utils.ActionCode;
import com.s4m.jee.ecole.wrappers.EleveLstWrap;
import com.s4m.jee.ecole.wrappers.EleveWrap;




public class EleveMetier {

	public static String processAddEleve(HttpServletRequest request) {

		String pagejsp = "/WEB-INF/error.jsp";
		String addornot = "not added";
		String num = request.getParameter("numelev"); // a partir de chaque formulaire HTML/XHTML/JSTL/JSP

		EleveWrap elevToFind = EleveDao.getEleveByNum(num);

		if (elevToFind.getCodeaction() == ActionCode.EMPTY_RESULT) {
			String nom = request.getParameter("nomelev"); // a partir de chaque formulaire HTML/XHTML/JSTL/JSP
			int age = Integer.parseInt(request.getParameter("agelev")); // a partir de chaque formulaire
																		// HTML/XHTML/JSTL/JSP
			String adresse = request.getParameter("adresselev"); // a partir de chaque formulaire
																	// HTML/XHTML/JSTL/JSP
			Eleve elnew = new Eleve(num, 0, nom, age, adresse);
			int code = EleveDao.addEleve(elnew);
			System.out.println("COde de l'op�ration : " + code);
			if (code == 1) {
				addornot = "Student " + elnew.getNom() + " added with success !!";
			}
			request.setAttribute("txtconfirmationadd", addornot);
			pagejsp = "/confirmationadd.jsp";
		} else {
			request.setAttribute("txterro", "Erreur Eleve Existant");
			pagejsp = "/addeleve.jsp";
		}
		return pagejsp;
	}

	public static String processGetEleveBynum(HttpServletRequest request) {
		String numelev = request.getParameter("numelev");
		// recherche vide : on affiche tous les eleves
		if (numelev == null || numelev.trim().isEmpty()) {
			return processGetAllEleves(request);
		}
		EleveWrap erecup = EleveDao.getEleveByNum(numelev.trim());
		if (erecup.getCodeaction() == ActionCode.SUCCESS_RESULT) {
			// le tableau ne contient que l'eleve trouve
			request.setAttribute("allelevs", Collections.singletonList(erecup.getElv()));
		} else {
			request.setAttribute("txtresult", "L'eleve (" + numelev + ") not found");
		}
		return "/alleleves.jsp";
	}

	public static String processDeleteEleve(HttpServletRequest request) {
		// TODO Auto-generated method stub
		return null;
	}

	public static String processGetAllEleves(HttpServletRequest request) {
		String pagejsp = "/WEB-INF/error.jsp";
		EleveLstWrap allelevswrp ;
			allelevswrp = EleveDao.getAllEleves();
			if(allelevswrp.getCodeaction() != ActionCode.EMPTY_RESULT) {
				request.setAttribute("allelevs", allelevswrp.getLstelv());
			}
			else {
				request.setAttribute("allelevs", null);
			}
	
		pagejsp = "/alleleves.jsp";
		return pagejsp;
	}

	public static String processUpdateEleve(HttpServletRequest request) {
		// TODO Auto-generated method stub
		return null;
	}
	
	/** Associe le numero de chaque eleve a son nom */
	public static Map<String, String> getNomsParNum() {
		Map<String, String> noms = new HashMap<String, String>();
		EleveLstWrap wrp = EleveDao.getAllEleves();
		if (wrp.getCodeaction() == ActionCode.SUCCESS_RESULT) {
			for (Eleve e : wrp.getLstelv()) {
				noms.put(e.getNum(), e.getNom());
			}
		}
		return noms;
	}

	//To develop other cases

}
