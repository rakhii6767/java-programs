package com.oops;

interface Annimal{
	 public  static final int age =10;
	 public abstract void sound();
	 public abstract void walk();
}

class tiger implements Annimal{
	@ Override
	public  void sound() {
		System.out.println(" tiger sounds like humans");
		 
	 }

	@Override
	public void walk() {
		System.out.println(" tiger wallk like a humans ");	
	}
}

public class Interfaceprivate {

	public static void main(String[] args) {
		 tiger t1 = new  tiger ();
		 t1.sound();
		 t1.walk();
		 System.out.println(Annimal.age);
		 
	

	}

}
