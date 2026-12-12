package com.s4m.jee.ecole.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.s4m.jee.ecole.beans.Uv;
import com.s4m.jee.ecole.dao.UvDao;
import com.s4m.jee.ecole.utils.ActionCode;
import com.s4m.jee.ecole.wrappers.UvLstWrap;
import com.s4m.jee.ecole.wrappers.UvWrap;

class UvDaoTest {

	private void clean() {
		UvDao.deleteUvByCode("TUV01");
		UvDao.deleteUvByCode("TUV02");
		UvDao.deleteUvByCode("TUV03");
	}

	@BeforeEach
	public void setUp() throws Exception {
		clean();
		assertEquals(1, UvDao.addUv(new Uv("TUV01", 40, "Bat A - salle 12")));
		assertEquals(1, UvDao.addUv(new Uv("TUV02", 10, "Bat B - salle 3")));
	}

	@AfterEach
	public void tearDown() throws Exception {
		clean();
	}

	private static boolean contains(UvLstWrap w, String code) {
		if (w.getLstuv() == null) {
			return false;
		}
		for (Uv u : w.getLstuv()) {
			if (code.equals(u.getCode())) {
				return true;
			}
		}
		return false;
	}

	@Test
	void testGetUvByCode() {
		UvWrap w = UvDao.getUvByCode("TUV01");
		assertEquals(ActionCode.SUCCESS_RESULT, w.getCodeaction());
		assertEquals(40, w.getUv().getNbh());
		assertEquals("Bat A - salle 12", w.getUv().getCoord());

		w = UvDao.getUvByCode("INCONNUE");
		assertEquals(ActionCode.EMPTY_RESULT, w.getCodeaction());
		assertNull(w.getUv());
	}

	@Test
	void testDeleteUvByCode() {
		assertEquals(1, UvDao.deleteUvByCode("TUV02"));
		assertEquals(ActionCode.EMPTY_RESULT, UvDao.getUvByCode("TUV02").getCodeaction());
		assertEquals(0, UvDao.deleteUvByCode("TUV02"));
	}

	@Test
	void testUpdateUvNbhByCode() {
		assertEquals(1, UvDao.updateUvNbhByCode("TUV01", 55));
		assertEquals(55, UvDao.getUvByCode("TUV01").getUv().getNbh());
		assertEquals(0, UvDao.updateUvNbhByCode("INCONNUE", 10));
	}

	@Test
	void testUpdateUvCoordByCode() {
		assertEquals(1, UvDao.updateUvCoordByCode("TUV01", "Bat C - amphi 1"));
		assertEquals("Bat C - amphi 1", UvDao.getUvByCode("TUV01").getUv().getCoord());
		assertEquals(0, UvDao.updateUvCoordByCode("INCONNUE", "x"));
	}

	@Test
	void testAddUv() {
		assertEquals(1, UvDao.addUv(new Uv("TUV03", 25, "Bat D")));
		assertEquals(ActionCode.GENERAL_ERROR, UvDao.addUv(new Uv("TUV03", 1, "Doublon")));
	}

	@Test
	void testGetAllUvs() {
		UvLstWrap w = UvDao.getAllUvs();
		assertEquals(ActionCode.SUCCESS_RESULT, w.getCodeaction());
		assertTrue(contains(w, "TUV01") && contains(w, "TUV02"));
	}

	@Test
	void testGetUvsNbhSup() {
		UvLstWrap w = UvDao.getUvsNbhSup(20);
		assertEquals(ActionCode.SUCCESS_RESULT, w.getCodeaction());
		assertTrue(contains(w, "TUV01")); // 40 > 20
		assertFalse(contains(w, "TUV02")); // 10 <= 20
		assertEquals(ActionCode.EMPTY_RESULT, UvDao.getUvsNbhSup(100000).getCodeaction());
	}
}
