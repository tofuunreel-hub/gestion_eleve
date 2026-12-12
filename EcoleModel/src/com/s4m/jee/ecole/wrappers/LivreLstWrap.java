package com.s4m.jee.ecole.wrappers;

import java.util.ArrayList;

import com.s4m.jee.ecole.beans.Livre;

/**
 * Wrapper qui permet de retourner une liste de Livre en plus de son code d'action
 * (1 = résultats, 0 = aucun résultat (liste null), -1 = erreur SQL, -2 = autre erreur).
 */
public class LivreLstWrap {
	private ArrayList<Livre> lstlivre;
	private int codeaction;

	public LivreLstWrap(ArrayList<Livre> lstlivre, int codeaction) {
		super();
		this.lstlivre = lstlivre;
		this.codeaction = codeaction;
	}

	public LivreLstWrap() {
		super();
	}

	public ArrayList<Livre> getLstlivre() {
		return lstlivre;
	}

	public void setLstlivre(ArrayList<Livre> lstlivre) {
		this.lstlivre = lstlivre;
	}

	public int getCodeaction() {
		return codeaction;
	}

	public void setCodeaction(int codeaction) {
		this.codeaction = codeaction;
	}
}
