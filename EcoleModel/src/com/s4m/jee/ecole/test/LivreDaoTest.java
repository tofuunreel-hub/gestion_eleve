package com.s4m.jee.ecole.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.s4m.jee.ecole.beans.Eleve;
import com.s4m.jee.ecole.beans.Livre;
import com.s4m.jee.ecole.dao.EleveDao;
import com.s4m.jee.ecole.dao.LivreDao;
import com.s4m.jee.ecole.utils.ActionCode;
import com.s4m.jee.ecole.wrappers.LivreLstWrap;
import com.s4m.jee.ecole.wrappers.LivreWrap;

class LivreDaoTest {

	@BeforeEach
	public void setUp() throws Exception {
		assertEquals(1, EleveDao.addEleve(new Eleve("LVTEST01", 0, "LECTEUR TEST", 25, "2 Rue des Livres Geneve")));
		assertEquals(1, LivreDao.addLivre(new Livre("TST-001", null, "Java pour les nuls", 0)));
		assertEquals(1, LivreDao.addLivre(new Livre("TST-002", null, "MySQL en pratique", 0)));
		assertEquals(1, LivreDao.addLivre(new Livre("TST-003", "LVTEST01", "L'art du JDBC", 20261001)));
	}

	@AfterEach
	public void tearDown() throws Exception {
		LivreDao.deleteLivreByCote("TST-001");
		LivreDao.deleteLivreByCote("TST-002");
		LivreDao.deleteLivreByCote("TST-003");
		EleveDao.deleteEleveBynum("LVTEST01");
	}

	private static boolean contientCote(LivreLstWrap w, String cote) {
		return w.getLstlivre() != null && w.getLstlivre().stream().anyMatch(l -> l.getCote().equals(cote));
	}

	@Test
	void testGetLivreByCote() {
		LivreWrap w = LivreDao.getLivreByCote("TST-003");
		assertEquals(ActionCode.SUCCESS_RESULT, w.getCodeaction());
		assertEquals("L'art du JDBC", w.getLivre().getTitre());
		assertEquals("LVTEST01", w.getLivre().getNum());
		assertEquals(20261001, w.getLivre().getDatepret());
		w = LivreDao.getLivreByCote("NOEXISTING");
		assertEquals(ActionCode.EMPTY_RESULT, w.getCodeaction());
		assertNull(w.getLivre());
	}

	@Test
	void testGetLivresByEleve() {
		LivreLstWrap w = LivreDao.getLivresByEleve("LVTEST01");
		assertEquals(ActionCode.SUCCESS_RESULT, w.getCodeaction());
		assertEquals(1, w.getLstlivre().size());
		assertEquals("TST-003", w.getLstlivre().get(0).getCote());
		assertEquals(ActionCode.EMPTY_RESULT, LivreDao.getLivresByEleve("NOEXISTING").getCodeaction());
	}

	@Test
	void testDeleteLivreByCote() {
		assertEquals(0, LivreDao.deleteLivreByCote("NOEXISTING"));
		assertEquals(1, LivreDao.addLivre(new Livre("TST-099", null, "A supprimer", 0)));
		assertEquals(1, LivreDao.deleteLivreByCote("TST-099"));
		assertEquals(ActionCode.EMPTY_RESULT, LivreDao.getLivreByCote("TST-099").getCodeaction());
	}

	@Test
	void testUpdateLivreEmprunteur() {
		assertEquals(1, LivreDao.updateLivreEmprunteur("LVTEST01", "TST-001"));
		assertEquals("LVTEST01", LivreDao.getLivreByCote("TST-001").getLivre().getNum());
		// livre rendu
		assertEquals(1, LivreDao.updateLivreEmprunteur(null, "TST-001"));
		assertNull(LivreDao.getLivreByCote("TST-001").getLivre().getNum());
		// livre inexistant
		assertEquals(0, LivreDao.updateLivreEmprunteur("LVTEST01", "NOEXISTING"));
	}

	@Test
	void testUpdateLivreTitre() {
		assertEquals(1, LivreDao.updateLivreTitre("TST-002", "MySQL : l'essentiel"));
		assertEquals("MySQL : l'essentiel", LivreDao.getLivreByCote("TST-002").getLivre().getTitre());
		assertEquals(0, LivreDao.updateLivreTitre("NOEXISTING", "x"));
	}

	@Test
	void testAddLivre() {
		Livre l = new Livre("TST-098", null, "Nouveau livre", 0);
		assertEquals(1, LivreDao.addLivre(l));
		// doublon : cote déjà présente
		assertEquals(ActionCode.GENERAL_ERROR, LivreDao.addLivre(l));
		assertEquals(1, LivreDao.deleteLivreByCote("TST-098"));
	}

	@Test
	void testGetLivresDisponibles() {
		LivreLstWrap w = LivreDao.getLivresDisponibles();
		assertEquals(ActionCode.SUCCESS_RESULT, w.getCodeaction());
		assertTrue(contientCote(w, "TST-001"));
		assertTrue(contientCote(w, "TST-002"));
		assertFalse(contientCote(w, "TST-003"));
	}

	@Test
	void testGetAllLivres() {
		LivreLstWrap w = LivreDao.getAllLivres();
		assertEquals(ActionCode.SUCCESS_RESULT, w.getCodeaction());
		assertTrue(w.getLstlivre().size() >= 3);
		assertTrue(contientCote(w, "TST-001"));
		assertTrue(contientCote(w, "TST-003"));
	}
}
