package com.s4m.jee.ecole.wrappers;

import java.util.ArrayList;

import com.s4m.jee.ecole.beans.Uv;

/**
 * Wrapper qui permet de retourner une liste de Uv en plus de son code d'action
 * (1 = résultats, 0 = aucun résultat (liste null), -1 = erreur SQL, -2 = autre erreur).
 */
public class UvLstWrap {
	private ArrayList<Uv> lstuv;
	private int codeaction;

	public UvLstWrap(ArrayList<Uv> lstuv, int codeaction) {
		super();
		this.lstuv = lstuv;
		this.codeaction = codeaction;
	}

	public UvLstWrap() {
		super();
	}

	public ArrayList<Uv> getLstuv() {
		return lstuv;
	}

	public void setLstuv(ArrayList<Uv> lstuv) {
		this.lstuv = lstuv;
	}

	public int getCodeaction() {
		return codeaction;
	}

	public void setCodeaction(int codeaction) {
		this.codeaction = codeaction;
	}
}
