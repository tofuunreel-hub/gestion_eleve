package com.s4m.jee.ecole.wrappers;

import java.util.ArrayList;

import com.s4m.jee.ecole.beans.Inscrit;

/** Retourne une liste d'objets Inscrit avec son code d'action */
public class InscritLstWrap {
	private ArrayList<Inscrit> lstInscrits;
	private int codeaction;

	public InscritLstWrap(ArrayList<Inscrit> lstInscrits, int codeaction) {
		this.lstInscrits = lstInscrits;
		this.codeaction = codeaction;
	}

	public InscritLstWrap() {
		this(null, 0);
	}

	public ArrayList<Inscrit> getLstInscrits() {
		return lstInscrits;
	}

	public void setLstInscrits(ArrayList<Inscrit> lstInscrits) {
		this.lstInscrits = lstInscrits;
	}

	public int getCodeaction() {
		return codeaction;
	}

	public void setCodeaction(int codeaction) {
		this.codeaction = codeaction;
	}
}
