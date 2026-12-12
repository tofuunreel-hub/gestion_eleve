package com.s4m.jee.ecole.wrappers;

import com.s4m.jee.ecole.beans.Livre;

/**
 * Wrapper qui permet de retourner un objet Livre en plus de son code d'action
 * (1 = trouvé, 0 = non trouvé, -1 = erreur SQL, -2 = autre erreur).
 */
public class LivreWrap {
	private Livre livre;
	private int codeaction;

	public LivreWrap(Livre livre, int codeaction) {
		super();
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
