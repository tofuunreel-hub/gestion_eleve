package com.s4m.jee.ecole.inter.controleur;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.s4m.jee.ecole.inter.metier.ChambreMetier;
import com.s4m.jee.ecole.inter.metier.EleveMetier;
import com.s4m.jee.ecole.inter.metier.InscritMetier;
import com.s4m.jee.ecole.inter.metier.LivreMetier;
import com.s4m.jee.ecole.inter.metier.UvMetier;

/**
 * Servlet implementation class ControleurPrincipal
 */
@WebServlet("/ControleurPrincipal")
public class ControleurPrincipal extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private String pagejsp;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public ControleurPrincipal() {
		super();
		// TODO Auto-generated constructor stub
	}
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		pagejsp = "/WEB-INF/error.jsp";
		// Mettre en place une architecture d'un controleur unique
		// 0- On se base sur un acces unique par un test sur un parametre
		// d'identification de la requete
		String idform = request.getParameter("idaction"); // a partir de chaque formulaire HTML/XHTML/JSTL/JSP
		/**********************************************************
		 * Traitement metier pour les fonctionnalites de l'eleve
		 *********************************************************/
		/** 1- Le cas d'une action de recherche d'un eleve par son numero */
		if (idform.equals("getelevebynum")) {
			pagejsp = EleveMetier.processGetEleveBynum(request);
		}
		/**2- Le cas d'ajout d'un eleve e partir d'un formulaire */
		else if (idform.equals("addEleve")) {
			//processGetAddEleve(request);
			pagejsp = EleveMetier.processAddEleve(request);
		}
		/**3- le cas de la suppression d'un eleve a partir d'un formulaire 
		 * le numero de l'eleve doit etre passe au niveau du formulaire*/
		else if (idform.equals("deleteEleveBynum")) {
			pagejsp = EleveMetier.processDeleteEleve(request);
		}
		/**4- le cas de recuperation de la liste des eleves*/
		else if (idform.equals("getallEleves")) {
			pagejsp = EleveMetier.processGetAllEleves(request);
		}
		/**5- le cas de la mise e jour d'un eleve de la liste des eleves
		 * le numero de l'eleve doit etre passe au niveau du formulaire*/
		else if (idform.equals("updateeleve")) {
			pagejsp = EleveMetier.processUpdateEleve(request);
		}		
		/**********************************************************
		 * Traitement metier pour les fonctionnalites de la chambre
		 *********************************************************/
		else if (idform.equals("editEleve")) {
			pagejsp = EleveMetier.processEditEleve(request);
		}
		else if (idform.equals("getallChambres")) {
			pagejsp = ChambreMetier.processGetAllChambres(request);
		}
		else if (idform.equals("searchchambre")) {
			pagejsp = ChambreMetier.processSearchChambre(request);
		}
		else if (idform.equals("addchambre")) {
			pagejsp = ChambreMetier.processAddChambre(request);
		}
		else if (idform.equals("editchambre")) {
			pagejsp = ChambreMetier.processEditChambre(request);
		}
		else if (idform.equals("updatechambre")) {
			pagejsp = ChambreMetier.processUpdateChambre(request);
		}
		else if (idform.equals("deletechambre")) {
			pagejsp = ChambreMetier.processDeleteChambre(request);
		}
		/**********************************************************
		 * Traitement metier pour les fonctionnalites de Livre
		 *********************************************************/
		else if (idform.equals("getallLivres")) {
			pagejsp = LivreMetier.processGetAllLivres(request);
		}
		else if (idform.equals("searchlivre")) {
			pagejsp = LivreMetier.processSearchLivre(request);
		}
		else if (idform.equals("addlivre")) {
			pagejsp = LivreMetier.processAddLivre(request);
		}
		else if (idform.equals("editlivre")) {
			pagejsp = LivreMetier.processEditLivre(request);
		}
		else if (idform.equals("updatelivre")) {
			pagejsp = LivreMetier.processUpdateLivre(request);
		}
		else if (idform.equals("deletelivre")) {
			pagejsp = LivreMetier.processDeleteLivre(request);
		}
		/**********************************************************
		 * Traitement metier pour les fonctionnalites de Uv
		 *********************************************************/
		else if (idform.equals("getallUvs")) {
			pagejsp = UvMetier.processGetAllUvs(request);
		}
		else if (idform.equals("searchuv")) {
			pagejsp = UvMetier.processSearchUv(request);
		}
		else if (idform.equals("adduv")) {
			pagejsp = UvMetier.processAddUv(request);
		}
		else if (idform.equals("edituv")) {
			pagejsp = UvMetier.processEditUv(request);
		}
		else if (idform.equals("updateuv")) {
			pagejsp = UvMetier.processUpdateUv(request);
		}
		else if (idform.equals("deleteuv")) {
			pagejsp = UvMetier.processDeleteUv(request);
		}
		/**********************************************************
		 * Traitement metier pour les fonctionnalites de Inscrit
		 *********************************************************/
		else if (idform.equals("getallInscrits")) {
			pagejsp = InscritMetier.processGetAllInscrits(request);
		}
		else if (idform.equals("searchinscrit")) {
			pagejsp = InscritMetier.processSearchInscrit(request);
		}
		else if (idform.equals("addinscrit")) {
			pagejsp = InscritMetier.processAddInscrit(request);
		}
		else if (idform.equals("editinscrit")) {
			pagejsp = InscritMetier.processEditInscrit(request);
		}
		else if (idform.equals("updateinscrit")) {
			pagejsp = InscritMetier.processUpdateInscrit(request);
		}
		else if (idform.equals("deleteinscrit")) {
			pagejsp = InscritMetier.processDeleteInscrit(request);
		}
		// Confirmer le dispatching
		this.getServletContext().getRequestDispatcher(pagejsp).forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}

}
