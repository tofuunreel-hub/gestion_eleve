package com.s4m.jee.ecole.wrappers;

import com.s4m.jee.ecole.beans.Chambre;

/**
 * Wrapper qui permet de retourner un objet Chambre en plus de son code d'action
 * (1 = trouvé, 0 = non trouvé, -1 = erreur SQL, -2 = autre erreur).
 */
public class ChambreWrap {
	private Chambre chambre;
	private int codeaction;

	public ChambreWrap(Chambre chambre, int codeaction) {
		super();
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
