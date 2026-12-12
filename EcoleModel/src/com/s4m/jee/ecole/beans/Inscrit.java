package com.s4m.jee.ecole.beans;

public class Inscrit {
	// attributs
	private String num;
	private String code;
	private float note;

	public Inscrit(String num, String code, float note) {
		super();
		this.num = num;
		this.code = code;
		this.note = note;
	}

	public Inscrit() {
		this(null, null, 0);
	}

	public String getNum() {
		return num;
	}

	public void setNum(String num) {
		this.num = num;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public float getNote() {
		return note;
	}

	public void setNote(float note) {
		this.note = note;
	}

	@Override
	public String toString() {
		return "Inscrit [num=" + num + ", code=" + code + ", note=" + note + "]";
	}

	public void affiche() {
		System.out.println(this.toString());
	}
}
