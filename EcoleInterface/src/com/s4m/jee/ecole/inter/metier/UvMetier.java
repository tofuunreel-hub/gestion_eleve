package com.s4m.jee.ecole.inter.metier;

import javax.servlet.http.HttpServletRequest;

import com.s4m.jee.ecole.dao.UvDao;
import com.s4m.jee.ecole.utils.ActionCode;
import com.s4m.jee.ecole.wrappers.UvLstWrap;

public class UvMetier {

	public static String processGetAllUvs(HttpServletRequest request) {
		UvLstWrap wrp = UvDao.getAllUvs();
		request.setAttribute("alluvs", wrp.getLstuv());
		if (wrp.getCodeaction() < ActionCode.EMPTY_RESULT) {
			request.setAttribute("txterro", "Erreur lors de l'acces a la base de donnees");
		}
		return "/alluvs.jsp";
	}

}
