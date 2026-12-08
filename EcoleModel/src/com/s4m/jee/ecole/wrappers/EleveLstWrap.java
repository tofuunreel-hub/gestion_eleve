package com.s4m.jee.ecole.wrappers;

/**
 * 
 * @author User Skills4Mind
 * 
 * @version v0.1
 * 
 * Le wrapper qui permet de retourner une liste d'élève en plus de son code d'erreur
 * 
 */

import java.util.ArrayList;

import com.s4m.jee.ecole.beans.Eleve;



public class EleveLstWrap {
	private ArrayList<Eleve> lstelv;
	private int codeaction;

	public EleveLstWrap(ArrayList<Eleve> lstelv, int codeaction) {
		super();
		this.lstelv = lstelv;
		this.codeaction = codeaction;
	}

	public EleveLstWrap() {
		super();
	}

	public ArrayList<Eleve> getLstelv() {
		return lstelv;
	}

	public void setLstelv(ArrayList<Eleve> lstelv) {
		this.lstelv = lstelv;
	}

	public int getCodeaction() {
		return codeaction;
	}

	public void setCodeaction(int codeaction) {
		this.codeaction = codeaction;
	}

}
