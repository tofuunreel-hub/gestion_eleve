package com.s4m.jee.ecole.beans;

import java.util.Date;

public class Livre {
	// attributs
	private String cote;
	private String num;
	private String titre;
	private Date datepret;

	public Livre(String cote, String num, String titre, Date datepret) {
		super();
		this.cote = cote;
		this.num = num;
		this.titre = titre;
		this.datepret = datepret;
	}

	public Livre() {
		this("", null, "", null);
	}

	public String getCote() {
		return cote;
	}

	public void setCote(String cote) {
		this.cote = cote;
	}

	public String getNum() {
		return num;
	}

	public void setNum(String num) {
		this.num = num;
	}

	public String getTitre() {
		return titre;
	}

	public void setTitre(String titre) {
		this.titre = titre;
	}

	public Date getDatepret() {
		return datepret;
	}

	public void setDatepret(Date datepret) {
		this.datepret = datepret;
	}

	@Override
	public String toString() {
		return "Livre [cote=" + cote + ", num=" + num + ", titre=" + titre + ", datepret=" + datepret + "]";
	}

	public void affiche() {
		System.out.println(this.toString());
	}
}
