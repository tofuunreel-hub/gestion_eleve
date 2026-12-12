package com.s4m.jee.ecole.wrappers;

import com.s4m.jee.ecole.beans.Livre;

/** Retourne un objet Livre avec son code d'action */
public class LivreWrap {
	private Livre livre;
	private int codeaction;

	public LivreWrap(Livre livre, int codeaction) {
		this.livre = livre;
		this.codeaction = codeaction;
	}

	public LivreWrap() {
		this(null, 0);
	}

	public Livre getLivre() {
		return livre;
	}

	public void setLivre(Livre livre) {
		this.livre = livre;
	}

	public int getCodeaction() {
		return codeaction;
	}

	public void setCodeaction(int codeaction) {
		this.codeaction = codeaction;
	}
}
