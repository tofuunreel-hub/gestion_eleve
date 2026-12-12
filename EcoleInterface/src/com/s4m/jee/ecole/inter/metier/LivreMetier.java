package com.s4m.jee.ecole.inter.metier;

import javax.servlet.http.HttpServletRequest;

import com.s4m.jee.ecole.dao.LivreDao;
import com.s4m.jee.ecole.utils.ActionCode;
import com.s4m.jee.ecole.wrappers.LivreLstWrap;

public class LivreMetier {

	public static String processGetAllLivres(HttpServletRequest request) {
		LivreLstWrap wrp = LivreDao.getAllLivres();
		request.setAttribute("alllivres", wrp.getLstlivre());
		if (wrp.getCodeaction() < ActionCode.EMPTY_RESULT) {
			request.setAttribute("txterro", "Erreur lors de l'acces a la base de donnees");
		}
		request.setAttribute("noms", EleveMetier.getNomsParNum());
		return "/alllivres.jsp";
	}

}
