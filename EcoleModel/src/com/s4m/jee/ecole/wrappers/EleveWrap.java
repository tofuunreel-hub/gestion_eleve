package com.s4m.jee.ecole.wrappers;

import com.s4m.jee.ecole.beans.Eleve;

/**
 * 
 * @author User Skills4Mind
 * 
 * @version v0.1
 * 
 * Le wrapper qui permet de retourner un élève en plus de son code d'erreur
 * 
 */


public class EleveWrap {
	private Eleve elv;
	private int codeaction;
	
	//constructeurs
	public EleveWrap(Eleve elv, int codeaction) {
		super();
		this.elv = elv;
		this.codeaction = codeaction;
	}
	public EleveWrap() {
		this(null, 0);
	}
	public Eleve getElv() {
		return elv;
	}
	public void setElv(Eleve elv) {
		this.elv = elv;
	}
	public int getCodeaction() {
		return codeaction;
	}
	public void setCodeaction(int codeaction) {
		this.codeaction = codeaction;
	}
}