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

	public static String processDeleteInscrit(HttpServletRequest request) {
		int code = InscritDao.deleteInscription(EditForm.param(request, "num"), EditForm.param(request, "code"));
		request.setAttribute("txtinfo", EditForm.msgDelete(code));
		return processGetAllInscrits(request);
	}

	public static String processEditInscrit(HttpServletRequest request) {
		String num = EditForm.param(request, "num");
		String code = EditForm.param(request, "code");
		// l'inscription est retrouvee dans la liste (pas de getter unitaire dans le DAO)
		InscritLstWrap wrp = InscritDao.getAllInscriptions();
		if (wrp.getCodeaction() == ActionCode.SUCCESS_RESULT) {
			for (com.s4m.jee.ecole.beans.Inscrit i : wrp.getLstinscrit()) {
				if (i.getNum().equals(num) && i.getCode().equals(code)) {
					request.setAttribute("editform",
							new EditForm("Modifier la note de " + num + " en " + code, "updateinscrit", "getallInscrits")
									.key("num", num).key("code", code).field("note", "Note", i.getNote()));
					return "/edit.jsp";
				}
			}
		}
		request.setAttribute("txtinfo", EditForm.msgUpdate(ActionCode.EMPTY_RESULT));
		return processGetAllInscrits(request);
	}

	public static String processUpdateInscrit(HttpServletRequest request) {
		try {
			float note = Float.parseFloat(EditForm.param(request, "note").replace(',', '.'));
			int res = InscritDao.updateNoteInscrit(EditForm.param(request, "num"), EditForm.param(request, "code"),
					note);
			request.setAttribute("txtinfo", EditForm.msgUpdate(res));
		} catch (NumberFormatException ex) {
			request.setAttribute("txtinfo", "Erreur : la note doit etre un nombre.");
		}
		return processGetAllInscrits(request);
	}


	/** Recherche par numero d'eleve : toutes ses inscriptions */
	public static String processSearchInscrit(HttpServletRequest request) {
		String q = EditForm.param(request, "q");
		if (q.isEmpty()) {
			return processGetAllInscrits(request);
		}
		InscritLstWrap wrp = InscritDao.getAllInscriptions();
		java.util.List<com.s4m.jee.ecole.beans.Inscrit> found = new java.util.ArrayList<com.s4m.jee.ecole.beans.Inscrit>();
		if (wrp.getCodeaction() == ActionCode.SUCCESS_RESULT) {
			for (com.s4m.jee.ecole.beans.Inscrit i : wrp.getLstinscrit()) {
				if (i.getNum().equals(q)) {
					found.add(i);
				}
			}
		}
		if (found.isEmpty()) {
			request.setAttribute("txtinfo", "Aucune inscription pour l'eleve (" + q + ").");
		} else {
			request.setAttribute("allinscrits", found);
		}
		request.setAttribute("noms", EleveMetier.getNomsParNum());
		return "/allinscrits.jsp";
	}

	public static String processAddInscrit(HttpServletRequest request) {
		try {
			com.s4m.jee.ecole.beans.Inscrit i = new com.s4m.jee.ecole.beans.Inscrit(EditForm.param(request, "num"),
					EditForm.param(request, "code"),
					Float.parseFloat(EditForm.param(request, "note").replace(',', '.')));
			request.setAttribute("txtinfo", EditForm.msgAdd(InscritDao.addInscrit(i)));
		} catch (NumberFormatException ex) {
			request.setAttribute("txtinfo", "Erreur : la note doit etre un nombre.");
		}
		return processGetAllInscrits(request);
	}

}
