package com.s4m.jee.ecole.test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Calendar;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.s4m.jee.ecole.beans.Chambre;
import com.s4m.jee.ecole.beans.Eleve;
import com.s4m.jee.ecole.dao.ChambreDao;
import com.s4m.jee.ecole.dao.EleveDao;
import com.s4m.jee.ecole.utils.ActionCode;
import com.s4m.jee.ecole.wrappers.EleveLstWrap;
import com.s4m.jee.ecole.wrappers.EleveWrap;

class EleveDaoTest {

	private static final int NO_CHAMBRE_TEST = 9001;

	@BeforeEach
	public void setUp() throws Exception {
		int insert = 1;
		assertEquals(insert, EleveDao.addEleve(new Eleve("AGUE001", 0, "AGUEH MAX", 40, "18 Rue Labat 75018 Paris")));
		assertEquals(insert, EleveDao.addEleve(new Eleve("MOHAMED002", 0, "MOHAMED LAHBIB", 22, "19 Rue Le Monde Paris")));
		assertEquals(insert,
				EleveDao.addEleve(new Eleve("KAMTO005", 0, "KAMTO Diogène", 50, "54 Rue des Ebisoires 78300 Poissy")));
		assertEquals(insert,
				EleveDao.addEleve(new Eleve("NOED004", 0, "SCHMIDT Noe", 52, "79 Rue des Poules 75015 Paris")));
		assertEquals(insert,
				EleveDao.addEleve(new Eleve("MARI003", 0, "MARIAM BELHADJ", 30, "12 Rue du louvre 75013 Paris")));
		assertEquals(insert,
				EleveDao.addEleve(new Eleve("TAHAE002", 0, "TAHA RIDENE", 30, "12 Rue des Chantiers 78000 Versailles")));
	}

	@AfterEach
	public void tearDown() throws Exception {
		int delete = 1;
		assertEquals(delete, EleveDao.deleteEleveBynum("AGUE001"));
		assertEquals(delete, EleveDao.deleteEleveBynum("MOHAMED002"));
		assertEquals(delete, EleveDao.deleteEleveBynum("KAMTO005"));
		assertEquals(delete, EleveDao.deleteEleveBynum("NOED004"));
		assertEquals(delete, EleveDao.deleteEleveBynum("MARI003"));
		assertEquals(delete, EleveDao.deleteEleveBynum("TAHAE002"));
	}

	/** vrai si la liste contient un élève ayant ce numéro */
	private static boolean contientNum(EleveLstWrap w, String num) {
		return w.getLstelv() != null && w.getLstelv().stream().anyMatch(e -> e.getNum().equals(num));
	}

	@Test
	void testGetEleveByNum() {
		EleveWrap e_ref = new EleveWrap(new Eleve("AGUE001", 0, "AGUEH MAX", 40, "18 Rue Labat 75018 Paris"), 1);
		EleveWrap e = EleveDao.getEleveByNum("AGUE001");
		assertEquals(ActionCode.SUCCESS_RESULT, e.getCodeaction());
		e.getElv().affiche();
		assertEquals(e_ref.getElv().getAge(), e.getElv().getAge());
		assertEquals(e_ref.getElv().getAdresse(), e.getElv().getAdresse());
		assertEquals(e_ref.getElv().getNom(), e.getElv().getNom());
		assertEquals(e_ref.getCodeaction(), e.getCodeaction());
		e = EleveDao.getEleveByNum("NOTEXIST000");
		assertEquals(ActionCode.EMPTY_RESULT, e.getCodeaction());
		assertNull(e.getElv());
	}

	@Test
	void testGetElevesByNom() {
		EleveLstWrap w = EleveDao.getElevesByNom("TAHA RIDENE");
		assertEquals(ActionCode.SUCCESS_RESULT, w.getCodeaction());
		assertTrue(contientNum(w, "TAHAE002"));
		assertTrue(w.getLstelv().stream().allMatch(e -> e.getNom().equals("TAHA RIDENE")));
		w = EleveDao.getElevesByNom("NOM QUI N'EXISTE PAS");
		assertEquals(ActionCode.EMPTY_RESULT, w.getCodeaction());
		assertNull(w.getLstelv());
	}

	@Test
	void testGetEleveByNo() {
		assertEquals(1, ChambreDao.addChambre(new Chambre(null, NO_CHAMBRE_TEST, 400)));
		try {
			assertEquals(1, EleveDao.updateEleveNumChambreBynum("AGUE001", NO_CHAMBRE_TEST));
			EleveLstWrap w = EleveDao.getEleveByNo(NO_CHAMBRE_TEST);
			assertEquals(ActionCode.SUCCESS_RESULT, w.getCodeaction());
			assertEquals(1, w.getLstelv().size());
			assertEquals("AGUE001", w.getLstelv().get(0).getNum());
			assertEquals(NO_CHAMBRE_TEST, w.getLstelv().get(0).getNo());
		} finally {
			EleveDao.updateEleveNumChambreBynum("AGUE001", 0);
			ChambreDao.deleteChambreByNo(NO_CHAMBRE_TEST);
		}
		assertEquals(ActionCode.EMPTY_RESULT, EleveDao.getEleveByNo(NO_CHAMBRE_TEST).getCodeaction());
	}

	@Test
	void testDeleteEleveBynum() {
		int nb = EleveDao.deleteEleveBynum("NOEXISTING");
		assertEquals(0, nb);
		int insert = 1;
		assertEquals(insert,
				EleveDao.addEleve(new Eleve("GIOVANNI008", 0, "GIOVANNI FERRETTI", 22, "18 Rue des acacias Geneve")));
		nb = EleveDao.deleteEleveBynum("GIOVANNI008");
		assertEquals(1, nb);
		assertEquals(ActionCode.EMPTY_RESULT, EleveDao.getEleveByNum("GIOVANNI008").getCodeaction());
	}

	@Test
	void testUpdateEleveAdresseBynum() {
		// l'apostrophe ne doit pas casser la requête
		String nouvelle = "5 Rue de l'église 1201 Genève";
		assertEquals(1, EleveDao.updateEleveAdresseBynum("MOHAMED002", nouvelle));
		assertEquals(nouvelle, EleveDao.getEleveByNum("MOHAMED002").getElv().getAdresse());
		assertEquals(0, EleveDao.updateEleveAdresseBynum("NOEXISTING", nouvelle));
	}

	@Test
	void testUpdateEleveNumChambreBynum() {
		assertEquals(1, ChambreDao.addChambre(new Chambre(null, NO_CHAMBRE_TEST, 400)));
		try {
			assertEquals(1, EleveDao.updateEleveNumChambreBynum("KAMTO005", NO_CHAMBRE_TEST));
			assertEquals(NO_CHAMBRE_TEST, EleveDao.getEleveByNum("KAMTO005").getElv().getNo());
			assertEquals(0, EleveDao.updateEleveNumChambreBynum("NOEXISTING", NO_CHAMBRE_TEST));
			// retrait de la chambre
			assertEquals(1, EleveDao.updateEleveNumChambreBynum("KAMTO005", 0));
			assertEquals(0, EleveDao.getEleveByNum("KAMTO005").getElv().getNo());
		} finally {
			EleveDao.updateEleveNumChambreBynum("KAMTO005", 0);
			ChambreDao.deleteChambreByNo(NO_CHAMBRE_TEST);
		}
	}

	@Test
	void testAddEleve() {
		int insert_true = 1;
		int delete_true = 1;
		Eleve nouveau = new Eleve("JULIAE003", 0, "JULIA VARONE", 23, "18 Rue des acacias Geneve");
		assertEquals(insert_true, EleveDao.addEleve(nouveau));
		// doublon : clé primaire déjà présente
		assertEquals(ActionCode.GENERAL_ERROR, EleveDao.addEleve(nouveau));
		EleveWrap w = EleveDao.getEleveByNum("JULIAE003");
		assertEquals("JULIA VARONE", w.getElv().getNom());
		assertEquals(delete_true, EleveDao.deleteEleveBynum("JULIAE003"));
	}

	@Test
	void testGetElevesByAge() {
		EleveLstWrap w = EleveDao.getElevesByAge(30);
		assertEquals(ActionCode.SUCCESS_RESULT, w.getCodeaction());
		assertTrue(contientNum(w, "MARI003"));
		assertTrue(contientNum(w, "TAHAE002"));
		assertFalse(contientNum(w, "AGUE001"));
		assertTrue(w.getLstelv().stream().allMatch(e -> e.getAge() == 30));
		assertEquals(ActionCode.EMPTY_RESULT, EleveDao.getElevesByAge(199).getCodeaction());
	}

	@Test
	void testGetLstElevesByDateNaissance() {
		int annee = Calendar.getInstance().get(Calendar.YEAR) - 30;
		EleveLstWrap w = EleveDao.getLstElevesByDateNaissance(annee);
		assertEquals(ActionCode.SUCCESS_RESULT, w.getCodeaction());
		assertTrue(contientNum(w, "MARI003"));
		assertTrue(contientNum(w, "TAHAE002"));
	}

	@Test
	void testGetAllEleves() {
		EleveLstWrap w = EleveDao.getAllEleves();
		assertEquals(ActionCode.SUCCESS_RESULT, w.getCodeaction());
		assertTrue(w.getLstelv().size() >= 6);
		assertTrue(contientNum(w, "AGUE001"));
		assertTrue(contientNum(w, "NOED004"));
	}
}
