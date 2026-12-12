package com.s4m.jee.ecole.beans;

public class Inscrit {
	// attributs
	private String code;
	private String num;
	private Float note;

	public Inscrit(String code, String num, Float note) {
		super();
		this.code = code;
		this.num = num;
		this.note = note;
	}

	public Inscrit() {
		this("", "", null);
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getNum() {
		return num;
	}

	public void setNum(String num) {
		this.num = num;
	}

	public Float getNote() {
		return note;
	}

	public void setNote(Float note) {
		this.note = note;
	}

	@Override
	public String toString() {
		return "Inscrit [code=" + code + ", num=" + num + ", note=" + note + "]";
	}

	public void affiche() {
		System.out.println(this.toString());
	}
}
