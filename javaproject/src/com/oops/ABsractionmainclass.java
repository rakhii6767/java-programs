package com.oops;

abstract class Animaal {
	abstract void sound();

	void eat() {
		System.out.println(" animal eats grass");
	}
}

	class peakock extends Animaal {

		@Override
		void sound() {
			System.out.println(" peakock fly in air");

		}

	}



public class ABsractionmainclass {

	public static void main(String[] args) {
		
		peakock p1 = new peakock ();
		p1.eat();
		p1.sound();
		

	}

}
