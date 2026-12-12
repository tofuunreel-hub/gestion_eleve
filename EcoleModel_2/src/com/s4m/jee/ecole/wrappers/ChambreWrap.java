package com.s4m.jee.ecole.wrappers;

import com.s4m.jee.ecole.beans.Chambre;

/** Retourne un objet Chambre avec son code d'action */
public class ChambreWrap {
	private Chambre chambre;
	private int codeaction;

	public ChambreWrap(Chambre chambre, int codeaction) {
		this.chambre = chambre;
		this.codeaction = codeaction;
	}

	public ChambreWrap() {
		this(null, 0);
	}

	public Chambre getChambre() {
		return chambre;
	}

	public void setChambre(Chambre chambre) {
		this.chambre = chambre;
	}

	public int getCodeaction() {
		return codeaction;
	}

	public void setCodeaction(int codeaction) {
		this.codeaction = codeaction;
	}
}
