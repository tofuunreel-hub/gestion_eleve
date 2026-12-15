package com.s4m.jee.ecole.inter.metier;

import javax.servlet.http.HttpServletRequest;

import com.s4m.jee.ecole.beans.Livre;
import com.s4m.jee.ecole.dao.LivreDao;
import com.s4m.jee.ecole.utils.ActionCode;
import com.s4m.jee.ecole.wrappers.LivreLstWrap;
import com.s4m.jee.ecole.wrappers.LivreWrap;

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

	public static String processDeleteLivre(HttpServletRequest request) {
		int code = LivreDao.deleteLivreByCote(EditForm.param(request, "cote"));
		request.setAttribute("txtinfo", EditForm.msgDelete(code));
		return processGetAllLivres(request);
	}

	public static String processEditLivre(HttpServletRequest request) {
		LivreWrap w = LivreDao.getLivreByCote(EditForm.param(request, "cote"));
		if (w.getCodeaction() != ActionCode.SUCCESS_RESULT) {
			request.setAttribute("txtinfo", EditForm.msgUpdate(w.getCodeaction()));
			return processGetAllLivres(request);
		}
		Livre l = w.getLivre();
		request.setAttribute("editform", new EditForm("Modifier le livre " + l.getCote(), "updatelivre", "getallLivres")
				.key("cote", l.getCote()).field("titre", "Titre", l.getTitre())
				.field("num", "Numero de l'eleve emprunteur (vide = disponible)", l.getNum()));
		return "/edit.jsp";
	}

	public static String processUpdateLivre(HttpServletRequest request) {
		String cote = EditForm.param(request, "cote");
		int code = EditForm.combine(LivreDao.updateLivreTitre(cote, EditForm.param(request, "titre")),
				LivreDao.updateLivreEmprunteur(EditForm.param(request, "num"), cote));
		request.setAttribute("txtinfo", EditForm.msgUpdate(code));
		return processGetAllLivres(request);
	}


	public static String processSearchLivre(HttpServletRequest request) {
		String q = EditForm.param(request, "q");
		if (q.isEmpty()) {
			return processGetAllLivres(request);
		}
		LivreWrap w = LivreDao.getLivreByCote(q);
		if (w.getCodeaction() == ActionCode.SUCCESS_RESULT) {
			request.setAttribute("alllivres", java.util.Collections.singletonList(w.getLivre()));
		} else {
			request.setAttribute("txtinfo", "Le livre (" + q + ") est introuvable.");
		}
		request.setAttribute("noms", EleveMetier.getNomsParNum());
		return "/alllivres.jsp";
	}

	public static String processAddLivre(HttpServletRequest request) {
		try {
			String date = EditForm.param(request, "datepret");
			Livre l = new Livre(EditForm.param(request, "cote"), EditForm.param(request, "num"),
					EditForm.param(request, "titre"), date.isEmpty() ? 0 : Integer.parseInt(date));
			request.setAttribute("txtinfo", EditForm.msgAdd(LivreDao.addLivre(l)));
		} catch (NumberFormatException ex) {
			request.setAttribute("txtinfo", "Erreur : la date doit etre au format AAAAMMJJ.");
		}
		return processGetAllLivres(request);
	}

}
