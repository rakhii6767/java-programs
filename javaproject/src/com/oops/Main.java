package com.oops;

abstract class  Animal{
	abstract  void sound ();
	abstract void love();
	
	void eat () {
		System.out.println(" doritha eats grass");
	}
}

class doritha extends Animal{

	@Override
	void sound() {
		System.out.println(" dog sounds liike doriha");	
	}

	@Override
	void love() {
		System.out.println("love never ends");
		
	}
	 
 }

public class Main {

	public static void main(String[] args) {
		doritha   a1 = new doritha ();  // Correct
		a1.sound();
		a1.love();

	}

}
