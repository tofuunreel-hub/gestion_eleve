package com.s4m.jee.ecole.inter.metier;

import javax.servlet.http.HttpServletRequest;

import com.s4m.jee.ecole.beans.Chambre;
import com.s4m.jee.ecole.dao.ChambreDao;
import com.s4m.jee.ecole.utils.ActionCode;
import com.s4m.jee.ecole.wrappers.ChambreLstWrap;
import com.s4m.jee.ecole.wrappers.ChambreWrap;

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

	public static String processDeleteChambre(HttpServletRequest request) {
		try {
			int code = ChambreDao.deleteChambreByNo(Integer.parseInt(EditForm.param(request, "no")));
			request.setAttribute("txtinfo", EditForm.msgDelete(code));
		} catch (NumberFormatException ex) {
			request.setAttribute("txtinfo", "Erreur : numero de chambre invalide.");
		}
		return processGetAllChambres(request);
	}

	public static String processEditChambre(HttpServletRequest request) {
		try {
			ChambreWrap w = ChambreDao.getChambreByNo(Integer.parseInt(EditForm.param(request, "no")));
			if (w.getCodeaction() == ActionCode.SUCCESS_RESULT) {
				Chambre c = w.getChambre();
				request.setAttribute("editform",
						new EditForm("Modifier la chambre " + c.getNo(), "updatechambre", "getallChambres")
								.key("no", String.valueOf(c.getNo()))
								.field("num", "Numero de l'eleve occupant (vide = libre)", c.getNum())
								.field("prix", "Prix", c.getPrix()));
				return "/edit.jsp";
			}
			request.setAttribute("txtinfo", EditForm.msgUpdate(w.getCodeaction()));
		} catch (NumberFormatException ex) {
			request.setAttribute("txtinfo", "Erreur : numero de chambre invalide.");
		}
		return processGetAllChambres(request);
	}

	public static String processUpdateChambre(HttpServletRequest request) {
		try {
			int no = Integer.parseInt(EditForm.param(request, "no"));
			double prix = Double.parseDouble(EditForm.param(request, "prix").replace(',', '.'));
			int code = EditForm.combine(ChambreDao.updateChambreOccupant(EditForm.param(request, "num"), no),
					ChambreDao.updateChambrePrix(no, prix));
			request.setAttribute("txtinfo", EditForm.msgUpdate(code));
		} catch (NumberFormatException ex) {
			request.setAttribute("txtinfo", "Erreur : numero de chambre ou prix invalide.");
		}
		return processGetAllChambres(request);
	}


	public static String processSearchChambre(HttpServletRequest request) {
		String q = EditForm.param(request, "q");
		if (q.isEmpty()) {
			return processGetAllChambres(request);
		}
		try {
			ChambreWrap w = ChambreDao.getChambreByNo(Integer.parseInt(q));
			if (w.getCodeaction() == ActionCode.SUCCESS_RESULT) {
				request.setAttribute("allchambres", java.util.Collections.singletonList(w.getChambre()));
			} else {
				request.setAttribute("txtinfo", "La chambre (" + q + ") est introuvable.");
			}
		} catch (NumberFormatException ex) {
			request.setAttribute("txtinfo", "Erreur : numero de chambre invalide.");
		}
		request.setAttribute("noms", EleveMetier.getNomsParNum());
		return "/allchambres.jsp";
	}

	public static String processAddChambre(HttpServletRequest request) {
		try {
			Chambre c = new Chambre(EditForm.param(request, "num"), Integer.parseInt(EditForm.param(request, "no")),
					Double.parseDouble(EditForm.param(request, "prix").replace(',', '.')));
			request.setAttribute("txtinfo", EditForm.msgAdd(ChambreDao.addChambre(c)));
		} catch (NumberFormatException ex) {
			request.setAttribute("txtinfo", "Erreur : numero de chambre ou prix invalide.");
		}
		return processGetAllChambres(request);
	}

}
