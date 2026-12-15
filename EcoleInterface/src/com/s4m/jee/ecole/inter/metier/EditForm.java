package com.s4m.jee.ecole.inter.metier;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Description d'un formulaire de modification generique (affiche par edit.jsp)
 * + petits utilitaires partages par les classes Metier.
 */
public class EditForm {

	private final String title;
	private final String updateAction; // idaction du traitement de mise a jour
	private final String backAction; // idaction de la liste (bouton Annuler)
	private final Map<String, String> keys = new LinkedHashMap<String, String>(); // identifiants (non modifiables)
	private final List<String[]> fields = new ArrayList<String[]>(); // {nom, libelle, valeur}

	public EditForm(String title, String updateAction, String backAction) {
		this.title = title;
		this.updateAction = updateAction;
		this.backAction = backAction;
	}

	public EditForm key(String name, String value) {
		keys.put(name, value);
		return this;
	}

	public EditForm field(String name, String label, Object value) {
		fields.add(new String[] { name, label, value == null ? "" : String.valueOf(value) });
		return this;
	}

	public String getTitle() {
		return title;
	}

	public String getUpdateAction() {
		return updateAction;
	}

	public String getBackAction() {
		return backAction;
	}

	public Map<String, String> getKeys() {
		return keys;
	}

	public List<String[]> getFields() {
		return fields;
	}

	/** Regroupe plusieurs codes DAO : le premier code d'erreur, sinon le plus grand. */
	public static int combine(int... codes) {
		int max = 0;
		for (int c : codes) {
			if (c < 0) {
				return c;
			}
			max = Math.max(max, c);
		}
		return max;
	}

	/** Message affiche apres une modification */
	public static String msgUpdate(int code) {
		if (code > 0) {
			return "Modification effectuee.";
		} else if (code == 0) {
			return "Aucune modification : element introuvable.";
		}
		return "Erreur : modification impossible (valeur ou reference invalide).";
	}

	/** Message affiche apres un ajout */
	public static String msgAdd(int code) {
		if (code > 0) {
			return "Ajout effectue.";
		} else if (code == -2) {
			return "Erreur : cet identifiant existe deja.";
		}
		return "Erreur : ajout impossible (valeur ou reference invalide).";
	}

	/** Message affiche apres une suppression */
	public static String msgDelete(int code) {
		if (code > 0) {
			return "Suppression effectuee.";
		} else if (code == 0) {
			return "Aucune suppression : element introuvable.";
		}
		return "Erreur : suppression impossible (element encore utilise ailleurs ?).";
	}

	/** Parametre vide ou null -> "" */
	public static String param(javax.servlet.http.HttpServletRequest request, String name) {
		String v = request.getParameter(name);
		return v == null ? "" : v.trim();
	}
}
