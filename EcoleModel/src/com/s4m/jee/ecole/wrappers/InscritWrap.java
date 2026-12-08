package com.s4m.jee.ecole.wrappers;

import com.s4m.jee.ecole.beans.Inscrit;

/** Retourne un objet Inscrit avec son code d'action */
public class InscritWrap {
	private Inscrit inscrit;
	private int codeaction;

	public InscritWrap(Inscrit inscrit, int codeaction) {
		this.inscrit = inscrit;
		this.codeaction = codeaction;
	}

	public InscritWrap() {
		this(null, 0);
	}

	public Inscrit getInscrit() {
		return inscrit;
	}

	public void setInscrit(Inscrit inscrit) {
		this.inscrit = inscrit;
	}

	public int getCodeaction() {
		return codeaction;
	}

	public void setCodeaction(int codeaction) {
		this.codeaction = codeaction;
	}
}
