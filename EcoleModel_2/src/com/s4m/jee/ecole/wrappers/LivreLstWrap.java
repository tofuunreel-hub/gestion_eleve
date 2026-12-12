package com.s4m.jee.ecole.wrappers;

import java.util.ArrayList;

import com.s4m.jee.ecole.beans.Livre;

/** Retourne une liste d'objets Livre avec son code d'action */
public class LivreLstWrap {
	private ArrayList<Livre> lstLivres;
	private int codeaction;

	public LivreLstWrap(ArrayList<Livre> lstLivres, int codeaction) {
		this.lstLivres = lstLivres;
		this.codeaction = codeaction;
	}

	public LivreLstWrap() {
		this(null, 0);
	}

	public ArrayList<Livre> getLstLivres() {
		return lstLivres;
	}

	public void setLstLivres(ArrayList<Livre> lstLivres) {
		this.lstLivres = lstLivres;
	}

	public int getCodeaction() {
		return codeaction;
	}

	public void setCodeaction(int codeaction) {
		this.codeaction = codeaction;
	}
}
