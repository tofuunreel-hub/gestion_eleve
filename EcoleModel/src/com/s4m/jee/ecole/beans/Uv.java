package com.s4m.jee.ecole.beans;

public class Uv {
	// attributs
	private String code;
	private int nbh;
	private String coord;

	public Uv(String code, int nbh, String coord) {
		super();
		this.code = code;
		this.nbh = nbh;
		this.coord = coord;
	}

	public Uv() {
		this(null, 0, null);
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public int getNbh() {
		return nbh;
	}

	public void setNbh(int nbh) {
		this.nbh = nbh;
	}

	public String getCoord() {
		return coord;
	}

	/** (anciennement mal nommée setNote dans le squelette) */
	public void setCoord(String coord) {
		this.coord = coord;
	}

	@Override
	public String toString() {
		return "Uv [code=" + code + ", nbh=" + nbh + ", coord=" + coord + "]";
	}

	public void affiche() {
		System.out.println(this.toString());
	}
}
