package com.s4m.jee.ecole.wrappers;

import com.s4m.jee.ecole.beans.Uv;

/** Retourne un objet Uv avec son code d'action */
public class UvWrap {
	private Uv uv;
	private int codeaction;

	public UvWrap(Uv uv, int codeaction) {
		this.uv = uv;
		this.codeaction = codeaction;
	}

	public UvWrap() {
		this(null, 0);
	}

	public Uv getUv() {
		return uv;
	}

	public void setUv(Uv uv) {
		this.uv = uv;
	}

	public int getCodeaction() {
		return codeaction;
	}

	public void setCodeaction(int codeaction) {
		this.codeaction = codeaction;
	}
}
