package com.s4m.jee.ecole.beans;

public class Chambre {
	// attributs
	private String num; // numéro de l'élève occupant (null/"" si chambre libre)
	private int no; // numéro de la chambre
	private double prix;

	public Chambre(String num, int no, double prix) {
		super();
		this.num = num;
		this.no = no;
		this.prix = prix;
	}

	public Chambre() {
		this(null, 0, 0);
	}

	public String getNum() {
		return num;
	}

	public void setNum(String num) {
		this.num = num;
	}

	public int getNo() {
		return no;
	}

	public void setNo(int no) {
		this.no = no;
	}

	public double getPrix() {
		return prix;
	}

	public void setPrix(double prix) {
		this.prix = prix;
	}

	@Override
	public String toString() {
		return "Chambre [num=" + num + ", no=" + no + ", prix=" + prix + "]";
	}

	public void affiche() {
		System.out.println(this.toString());
	}

}
