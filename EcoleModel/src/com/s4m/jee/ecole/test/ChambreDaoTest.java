package com.s4m.jee.ecole.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.s4m.jee.ecole.beans.Chambre;
import com.s4m.jee.ecole.beans.Eleve;
import com.s4m.jee.ecole.dao.ChambreDao;
import com.s4m.jee.ecole.dao.EleveDao;
import com.s4m.jee.ecole.utils.ActionCode;
import com.s4m.jee.ecole.wrappers.ChambreLstWrap;
import com.s4m.jee.ecole.wrappers.ChambreWrap;

class ChambreDaoTest {

	// numéros volontairement hauts pour ne pas entrer en conflit avec les données
	private static final int CH1 = 9101;
	private static final int CH2 = 9102;
	private static final int CH3 = 9103;

	@BeforeEach
	public void setUp() throws Exception {
		assertEquals(1, EleveDao.addEleve(new Eleve("CHTEST01", 0, "OCCUPANT TEST", 21, "1 Rue du Test Geneve")));
		assertEquals(1, ChambreDao.addChambre(new Chambre(null, CH1, 300)));
		assertEquals(1, ChambreDao.addChambre(new Chambre(null, CH2, 450.5)));
		assertEquals(1, ChambreDao.addChambre(new Chambre(null, CH3, 600)));
	}

	@AfterEach
	public void tearDown() throws Exception {
		// on libère les chambres avant de supprimer l'élève (clés étrangères)
		ChambreDao.updateChambreOccupant(null, CH1);
		ChambreDao.updateChambreOccupant(null, CH2);
		ChambreDao.updateChambreOccupant(null, CH3);
		ChambreDao.deleteChambreByNo(CH1);
		ChambreDao.deleteChambreByNo(CH2);
		ChambreDao.deleteChambreByNo(CH3);
		EleveDao.deleteEleveBynum("CHTEST01");
	}

	private static boolean contientNo(ChambreLstWrap w, int no) {
		return w.getLstchambre() != null && w.getLstchambre().stream().anyMatch(c -> c.getNo() == no);
	}

	@Test
	void testGetChambreByNo() {
		ChambreWrap w = ChambreDao.getChambreByNo(CH2);
		assertEquals(ActionCode.SUCCESS_RESULT, w.getCodeaction());
		assertEquals(CH2, w.getChambre().getNo());
		assertEquals(450.5, w.getChambre().getPrix(), 0.001);
		assertNull(w.getChambre().getNum());
		w = ChambreDao.getChambreByNo(99999);
		assertEquals(ActionCode.EMPTY_RESULT, w.getCodeaction());
		assertNull(w.getChambre());
	}

	@Test
	void testGetChambreByOccupant() {
		assertEquals(1, ChambreDao.updateChambreOccupant("CHTEST01", CH1));
		ChambreWrap w = ChambreDao.getChambreByOccupant("CHTEST01");
		assertEquals(ActionCode.SUCCESS_RESULT, w.getCodeaction());
		assertEquals(CH1, w.getChambre().getNo());
		assertEquals("CHTEST01", w.getChambre().getNum());
		assertEquals(ActionCode.EMPTY_RESULT, ChambreDao.getChambreByOccupant("NOEXISTING").getCodeaction());
	}

	@Test
	void testDeleteChambreByNo() {
		assertEquals(0, ChambreDao.deleteChambreByNo(99999));
		assertEquals(1, ChambreDao.addChambre(new Chambre(null, 9199, 100)));
		assertEquals(1, ChambreDao.deleteChambreByNo(9199));
		assertEquals(ActionCode.EMPTY_RESULT, ChambreDao.getChambreByNo(9199).getCodeaction());
	}

	@Test
	void testUpdateChambreOccupant() {
		assertEquals(1, ChambreDao.updateChambreOccupant("CHTEST01", CH1));
		assertEquals("CHTEST01", ChambreDao.getChambreByNo(CH1).getChambre().getNum());
		// libération de la chambre
		assertEquals(1, ChambreDao.updateChambreOccupant(null, CH1));
		assertNull(ChambreDao.getChambreByNo(CH1).getChambre().getNum());
		// chambre inexistante
		assertEquals(0, ChambreDao.updateChambreOccupant("CHTEST01", 99999));
	}

	@Test
	void testUpdateChambrePrix() {
		assertEquals(1, ChambreDao.updateChambrePrix(CH1, 333.33));
		assertEquals(333.33, ChambreDao.getChambreByNo(CH1).getChambre().getPrix(), 0.001);
		assertEquals(0, ChambreDao.updateChambrePrix(99999, 10));
	}

	@Test
	void testAddChambre() {
		assertEquals(1, ChambreDao.addChambre(new Chambre(null, 9198, 123)));
		// doublon : clé primaire déjà présente
		assertEquals(ActionCode.GENERAL_ERROR, ChambreDao.addChambre(new Chambre(null, 9198, 123)));
		assertEquals(1, ChambreDao.deleteChambreByNo(9198));
	}

	@Test
	void testGetChambresPrixSup() {
		ChambreLstWrap w = ChambreDao.getChambresPrixSup(400);
		assertEquals(ActionCode.SUCCESS_RESULT, w.getCodeaction());
		assertFalse(contientNo(w, CH1));
		assertTrue(contientNo(w, CH2));
		assertTrue(contientNo(w, CH3));
		assertTrue(w.getLstchambre().stream().allMatch(c -> c.getPrix() > 400));
		assertEquals(ActionCode.EMPTY_RESULT, ChambreDao.getChambresPrixSup(1000000).getCodeaction());
	}

	@Test
	void testGetAllChambres() {
		ChambreLstWrap w = ChambreDao.getAllChambres();
		assertEquals(ActionCode.SUCCESS_RESULT, w.getCodeaction());
		assertTrue(w.getLstchambre().size() >= 3);
		assertTrue(contientNo(w, CH1));
		assertTrue(contientNo(w, CH2));
		assertTrue(contientNo(w, CH3));
	}

	@Test
	void testGetChambresNonOccupees() {
		assertEquals(1, ChambreDao.updateChambreOccupant("CHTEST01", CH1));
		ChambreLstWrap w = ChambreDao.getChambresNonOccupees();
		assertEquals(ActionCode.SUCCESS_RESULT, w.getCodeaction());
		assertFalse(contientNo(w, CH1));
		assertTrue(contientNo(w, CH2));
		assertTrue(contientNo(w, CH3));
	}
}
