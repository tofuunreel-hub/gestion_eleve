package com.s4m.jee.ecole.wrappers;

import java.util.ArrayList;

import com.s4m.jee.ecole.beans.Chambre;

/** Retourne une liste d'objets Chambre avec son code d'action */
public class ChambreLstWrap {
	private ArrayList<Chambre> lstChambres;
	private int codeaction;

	public ChambreLstWrap(ArrayList<Chambre> lstChambres, int codeaction) {
		this.lstChambres = lstChambres;
		this.codeaction = codeaction;
	}

	public ChambreLstWrap() {
		this(null, 0);
	}

	public ArrayList<Chambre> getLstChambres() {
		return lstChambres;
	}

	public void setLstChambres(ArrayList<Chambre> lstChambres) {
		this.lstChambres = lstChambres;
	}

	public int getCodeaction() {
		return codeaction;
	}

	public void setCodeaction(int codeaction) {
		this.codeaction = codeaction;
	}
}
