package com.oops;

class Methodoverriding {
	void java() {
		System.out.println(" java is simpple");
	}
}

	class childclass extends   Methodoverriding{
		void java() {
			System.out.println("child class inheris property from prnt");
		}
		public static void main(String[] args) {
			
			 childclass c1 = new  childclass();
			 c1.java();
		}
	}


