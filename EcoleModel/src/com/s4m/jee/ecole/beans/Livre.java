package com.s4m.jee.ecole.beans;

public class Livre {
	// attributs
	private String cote; // clé primaire
	private String num; // numéro de l'élève emprunteur (null/"" si disponible)
	private String titre;
	private int datepret;

	public Livre(String cote, String num, String titre, int datepret) {
		super();
		this.cote = cote;
		this.num = num;
		this.titre = titre;
		this.datepret = datepret;
	}

	/** Constructeur d'origine conservé (livre sans cote ni emprunteur). */
	public Livre(String titre, int datepret) {
		this(null, null, titre, datepret);
	}

	public Livre() {
		this(null, null, null, 0);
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

	public int getDatepret() {
		return datepret;
	}

	public void setDatepret(int datepret) {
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
