package com.s4m.jee.ecole.beans;

public class Chambre {
		//attributs
		private String num;
		private int no;
		private float prix;
		
		public Chambre(String num, int no, float prix) {
			super();
			this.num = num;
			this.no = no;
			this.prix = prix;
		}
		
		public Chambre() {
			this(null, 0, 0f);
		}
		
		public String getNum() {
			return num;
		}

		public void setNum(String num) {
			this.num = num;
		}

		public int getNo() {
			return no;
		}

		public void setNo(int no) {
			this.no = no;
		}

		public float getPrix() {
			return prix;
		}

		public void setPrix(float prix) {
			this.prix = prix;
		}
		
		@Override
		public String toString() {
			return "Chambre [num=" + num + ", no=" + no + ", prix=" + prix + "]";
		}
		
		public void affiche() {
			System.out.println(this.toString());
		}
}
