package com.s4m.jee.ecole.wrappers;

import java.util.ArrayList;

import com.s4m.jee.ecole.beans.Chambre;

/**
 * Wrapper qui permet de retourner une liste de Chambre en plus de son code d'action
 * (1 = résultats, 0 = aucun résultat (liste null), -1 = erreur SQL, -2 = autre erreur).
 */
public class ChambreLstWrap {
	private ArrayList<Chambre> lstchambre;
	private int codeaction;

	public ChambreLstWrap(ArrayList<Chambre> lstchambre, int codeaction) {
		super();
		this.lstchambre = lstchambre;
		this.codeaction = codeaction;
	}

	public ChambreLstWrap() {
		super();
	}

	public ArrayList<Chambre> getLstchambre() {
		return lstchambre;
	}

	public void setLstchambre(ArrayList<Chambre> lstchambre) {
		this.lstchambre = lstchambre;
	}

	public int getCodeaction() {
		return codeaction;
	}

	public void setCodeaction(int codeaction) {
		this.codeaction = codeaction;
	}
}
