package com.s4m.jee.ecole.wrappers;

import java.util.ArrayList;

import com.s4m.jee.ecole.beans.Uv;

/** Retourne une liste d'objets Uv avec son code d'action */
public class UvLstWrap {
	private ArrayList<Uv> lstUvs;
	private int codeaction;

	public UvLstWrap(ArrayList<Uv> lstUvs, int codeaction) {
		this.lstUvs = lstUvs;
		this.codeaction = codeaction;
	}

	public UvLstWrap() {
		this(null, 0);
	}

	public ArrayList<Uv> getLstUvs() {
		return lstUvs;
	}

	public void setLstUvs(ArrayList<Uv> lstUvs) {
		this.lstUvs = lstUvs;
	}

	public int getCodeaction() {
		return codeaction;
	}

	public void setCodeaction(int codeaction) {
		this.codeaction = codeaction;
	}
}
