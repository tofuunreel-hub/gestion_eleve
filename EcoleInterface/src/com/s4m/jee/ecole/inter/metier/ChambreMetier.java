package com.s4m.jee.ecole.inter.metier;

import javax.servlet.http.HttpServletRequest;

import com.s4m.jee.ecole.dao.ChambreDao;
import com.s4m.jee.ecole.utils.ActionCode;
import com.s4m.jee.ecole.wrappers.ChambreLstWrap;

public class ChambreMetier {

	public static String processGetAllChambres(HttpServletRequest request) {
		ChambreLstWrap wrp = ChambreDao.getAllChambres();
		request.setAttribute("allchambres", wrp.getLstchambre());
		if (wrp.getCodeaction() < ActionCode.EMPTY_RESULT) {
			request.setAttribute("txterro", "Erreur lors de l'acces a la base de donnees");
		}
		request.setAttribute("noms", EleveMetier.getNomsParNum());
		return "/allchambres.jsp";
	}

}
