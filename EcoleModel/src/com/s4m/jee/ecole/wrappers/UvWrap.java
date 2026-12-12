package com.s4m.jee.ecole.wrappers;

import com.s4m.jee.ecole.beans.Uv;

/**
 * Wrapper qui permet de retourner un objet Uv en plus de son code d'action
 * (1 = trouvé, 0 = non trouvé, -1 = erreur SQL, -2 = autre erreur).
 */
public class UvWrap {
	private Uv uv;
	private int codeaction;

	public UvWrap(Uv uv, int codeaction) {
		super();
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
