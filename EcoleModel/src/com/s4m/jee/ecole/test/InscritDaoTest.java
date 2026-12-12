package com.s4m.jee.ecole.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.s4m.jee.ecole.beans.Eleve;
import com.s4m.jee.ecole.beans.Inscrit;
import com.s4m.jee.ecole.beans.Uv;
import com.s4m.jee.ecole.dao.EleveDao;
import com.s4m.jee.ecole.dao.InscritDao;
import com.s4m.jee.ecole.dao.UvDao;
import com.s4m.jee.ecole.utils.ActionCode;
import com.s4m.jee.ecole.wrappers.InscritLstWrap;

class InscritDaoTest {

	private void clean() {
		InscritDao.deleteInscription("TIN_E1", "TUVI1");
		InscritDao.deleteInscription("TIN_E1", "TUVI2");
		UvDao.deleteUvByCode("TUVI1");
		UvDao.deleteUvByCode("TUVI2");
		EleveDao.deleteEleveBynum("TIN_E1");
	}

	@BeforeEach
	public void setUp() throws Exception {
		clean();
		assertEquals(1, EleveDao.addEleve(new Eleve("TIN_E1", 0, "TEST INSCRIT", 22, "Adresse")));
		assertEquals(1, UvDao.addUv(new Uv("TUVI1", 40, "Bat A")));
		assertEquals(1, UvDao.addUv(new Uv("TUVI2", 20, "Bat B")));
		assertEquals(1, InscritDao.addInscrit(new Inscrit("TIN_E1", "TUVI1", 12.5f)));
		assertEquals(1, InscritDao.addInscrit(new Inscrit("TIN_E1", "TUVI2", 15f)));
	}

	@AfterEach
	public void tearDown() throws Exception {
		clean();
	}

	/** Retourne l'inscription (num, code) dans la liste, ou null. */
	private static Inscrit find(InscritLstWrap w, String num, String code) {
		if (w.getLstinscrit() == null) {
			return null;
		}
		for (Inscrit i : w.getLstinscrit()) {
			if (num.equals(i.getNum()) && code.equals(i.getCode())) {
				return i;
			}
		}
		return null;
	}

	@Test
	void testGetAllInscriptions() {
		InscritLstWrap w = InscritDao.getAllInscriptions();
		assertEquals(ActionCode.SUCCESS_RESULT, w.getCodeaction());
		assertTrue(w.getLstinscrit().size() >= 2);
		assertEquals(12.5f, find(w, "TIN_E1", "TUVI1").getNote(), 0.001f);
		assertEquals(15f, find(w, "TIN_E1", "TUVI2").getNote(), 0.001f);
	}

	@Test
	void testUpdateNoteInscrit() {
		assertEquals(1, InscritDao.updateNoteInscrit("TIN_E1", "TUVI1", 17.5f));
		assertEquals(17.5f, find(InscritDao.getAllInscriptions(), "TIN_E1", "TUVI1").getNote(), 0.001f);
		// l'autre inscription n'a pas bougé
		assertEquals(15f, find(InscritDao.getAllInscriptions(), "TIN_E1", "TUVI2").getNote(), 0.001f);
		// inscription inexistante
		assertEquals(0, InscritDao.updateNoteInscrit("TIN_E1", "INCONNUE", 10f));
	}

	@Test
	void testDeleteInscription() {
		assertEquals(1, InscritDao.deleteInscription("TIN_E1", "TUVI1"));
		InscritLstWrap w = InscritDao.getAllInscriptions();
		assertNull(find(w, "TIN_E1", "TUVI1"));
		assertNotNull(find(w, "TIN_E1", "TUVI2")); // seule l'inscription visée est supprimée
		assertEquals(0, InscritDao.deleteInscription("TIN_E1", "TUVI1"));
	}

	@Test
	void testAddInscrit() {
		assertEquals(ActionCode.GENERAL_ERROR, InscritDao.addInscrit(new Inscrit("TIN_E1", "TUVI1", 8f)));
	}
}
