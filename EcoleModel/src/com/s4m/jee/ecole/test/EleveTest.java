package com.s4m.jee.ecole.test;

import com.s4m.jee.ecole.beans.Eleve;
import com.s4m.jee.ecole.dao.EleveDao;
import com.s4m.jee.ecole.wrappers.EleveWrap;

//Ca n'est pas ce qu'il faut faire !
// il faut faire des tests unitaires

public class EleveTest {
	public static void main(String[] args) {
		EleveWrap e1 = EleveDao.getEleveByNum("AGUEH001");
		EleveWrap e2 = EleveDao.getEleveByNum("JULIA002");
		EleveWrap e4 = EleveDao.getEleveByNum("MOMO88");
		
		Eleve e3 = new Eleve("MOMO88", 0,"Mohamed",22,"Rue de la belle étoile");
		int nb = EleveDao.addEleve(e3);
		if(nb==1) {
			System.out.println("MOMO88 a été bien ajoutré");
		}
		else if(nb==-2){
			System.out.println("MOMO88 est déjà dans la base");

		}
		System.out.println("Le nombre d'uplet mis à jours : "+nb);

		if(e1!=null && e1.getElv() != null) {
			e1.getElv().affiche();			
		}
		else {
			System.out.println("L'élève AGUEH001 n'est pas dans la liste");
		}
		
		if(e2!=null && e2.getElv() != null) {
			e2.getElv().affiche();			
		}
		else {
			System.out.println("L'élève JULIA002 n'est pas dans la liste ");
		}
		
		if(e4!=null && e4.getElv() != null) {
			e4.getElv().affiche();			
		}
		else {
			System.out.println("L'élève MOMO88 n'est pas dans la liste. Code retourné: " + e4.getCodeaction());
		}
		

	}
}
