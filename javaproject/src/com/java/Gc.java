package com.java;

public class Gc { 
	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalize mehosd");
	}
	
	
	// mehod for anaonymus 
	void hello() {
		System.out.println("good morning");
	}

	public static void main(String[] args) {
		System.out.println("main metod sared");
	// nullify objct	
		Gc g1 = new Gc();
	System.out.println(g1);
		
		Gc g2 = new Gc();
		System.out.println(g2);
		
		Gc g3 = new Gc();
		System.out.println(g3);
		
		g1 = null;
		g2 =null;
		 
		//reassigning the objct
	g1=g3;
		// ananonymous objec....withou any refrnce crating an objct 
	new Gc ().hello();  
	
		System.out.println(g1);
		System.out.println(g2);
		System.out.println(g3);
		System.gc();
	}
}
		
		
		

	


