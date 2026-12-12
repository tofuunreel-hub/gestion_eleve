package com.s4m.jee.ecole.wrappers;

import java.util.ArrayList;

import com.s4m.jee.ecole.beans.Inscrit;

/**
 * Wrapper qui permet de retourner une liste de Inscrit en plus de son code d'action
 * (1 = résultats, 0 = aucun résultat (liste null), -1 = erreur SQL, -2 = autre erreur).
 */
public class InscritLstWrap {
	private ArrayList<Inscrit> lstinscrit;
	private int codeaction;

	public InscritLstWrap(ArrayList<Inscrit> lstinscrit, int codeaction) {
		super();
		this.lstinscrit = lstinscrit;
		this.codeaction = codeaction;
	}

	public InscritLstWrap() {
		super();
	}

	public ArrayList<Inscrit> getLstinscrit() {
		return lstinscrit;
	}

	public void setLstinscrit(ArrayList<Inscrit> lstinscrit) {
		this.lstinscrit = lstinscrit;
	}

	public int getCodeaction() {
		return codeaction;
	}

	public void setCodeaction(int codeaction) {
		this.codeaction = codeaction;
	}
}
