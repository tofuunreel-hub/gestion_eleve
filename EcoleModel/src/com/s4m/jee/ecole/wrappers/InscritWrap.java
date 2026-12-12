package com.s4m.jee.ecole.wrappers;

import com.s4m.jee.ecole.beans.Inscrit;

/**
 * Wrapper qui permet de retourner un objet Inscrit en plus de son code d'action
 * (1 = trouvé, 0 = non trouvé, -1 = erreur SQL, -2 = autre erreur).
 */
public class InscritWrap {
	private Inscrit inscrit;
	private int codeaction;

	public InscritWrap(Inscrit inscrit, int codeaction) {
		super();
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
