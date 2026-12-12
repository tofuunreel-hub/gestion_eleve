package com.s4m.jee.ecole.inter.metier;

import javax.servlet.http.HttpServletRequest;

import com.s4m.jee.ecole.dao.InscritDao;
import com.s4m.jee.ecole.utils.ActionCode;
import com.s4m.jee.ecole.wrappers.InscritLstWrap;

public class InscritMetier {

	public static String processGetAllInscrits(HttpServletRequest request) {
		InscritLstWrap wrp = InscritDao.getAllInscriptions();
		request.setAttribute("allinscrits", wrp.getLstinscrit());
		if (wrp.getCodeaction() < ActionCode.EMPTY_RESULT) {
			request.setAttribute("txterro", "Erreur lors de l'acces a la base de donnees");
		}
		request.setAttribute("noms", EleveMetier.getNomsParNum());
		return "/allinscrits.jsp";
	}

}
