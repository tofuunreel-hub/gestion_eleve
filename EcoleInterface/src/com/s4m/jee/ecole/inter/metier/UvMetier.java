package com.s4m.jee.ecole.inter.metier;

import javax.servlet.http.HttpServletRequest;

import com.s4m.jee.ecole.beans.Uv;
import com.s4m.jee.ecole.dao.UvDao;
import com.s4m.jee.ecole.utils.ActionCode;
import com.s4m.jee.ecole.wrappers.UvLstWrap;
import com.s4m.jee.ecole.wrappers.UvWrap;

public class UvMetier {

	public static String processGetAllUvs(HttpServletRequest request) {
		UvLstWrap wrp = UvDao.getAllUvs();
		request.setAttribute("alluvs", wrp.getLstuv());
		if (wrp.getCodeaction() < ActionCode.EMPTY_RESULT) {
			request.setAttribute("txterro", "Erreur lors de l'acces a la base de donnees");
		}
		return "/alluvs.jsp";
	}

	public static String processDeleteUv(HttpServletRequest request) {
		int code = UvDao.deleteUvByCode(EditForm.param(request, "code"));
		request.setAttribute("txtinfo", EditForm.msgDelete(code));
		return processGetAllUvs(request);
	}

	public static String processEditUv(HttpServletRequest request) {
		UvWrap w = UvDao.getUvByCode(EditForm.param(request, "code"));
		if (w.getCodeaction() != ActionCode.SUCCESS_RESULT) {
			request.setAttribute("txtinfo", EditForm.msgUpdate(w.getCodeaction()));
			return processGetAllUvs(request);
		}
		Uv uv = w.getUv();
		request.setAttribute("editform", new EditForm("Modifier l'UV " + uv.getCode(), "updateuv", "getallUvs")
				.key("code", uv.getCode()).field("nbh", "Nombre d'heures", uv.getNbh())
				.field("coord", "Coordonnees", uv.getCoord()));
		return "/edit.jsp";
	}

	public static String processUpdateUv(HttpServletRequest request) {
		String code = EditForm.param(request, "code");
		try {
			int nbh = Integer.parseInt(EditForm.param(request, "nbh"));
			int res = EditForm.combine(UvDao.updateUvNbhByCode(code, nbh),
					UvDao.updateUvCoordByCode(code, EditForm.param(request, "coord")));
			request.setAttribute("txtinfo", EditForm.msgUpdate(res));
		} catch (NumberFormatException ex) {
			request.setAttribute("txtinfo", "Erreur : le nombre d'heures doit etre un entier.");
		}
		return processGetAllUvs(request);
	}


	public static String processSearchUv(HttpServletRequest request) {
		String q = EditForm.param(request, "q");
		if (q.isEmpty()) {
			return processGetAllUvs(request);
		}
		UvWrap w = UvDao.getUvByCode(q);
		if (w.getCodeaction() == ActionCode.SUCCESS_RESULT) {
			request.setAttribute("alluvs", java.util.Collections.singletonList(w.getUv()));
		} else {
			request.setAttribute("txtinfo", "L'UV (" + q + ") est introuvable.");
		}
		return "/alluvs.jsp";
	}

	public static String processAddUv(HttpServletRequest request) {
		try {
			Uv uv = new Uv(EditForm.param(request, "code"), Integer.parseInt(EditForm.param(request, "nbh")),
					EditForm.param(request, "coord"));
			request.setAttribute("txtinfo", EditForm.msgAdd(UvDao.addUv(uv)));
		} catch (NumberFormatException ex) {
			request.setAttribute("txtinfo", "Erreur : le nombre d'heures doit etre un entier.");
		}
		return processGetAllUvs(request);
	}

}
