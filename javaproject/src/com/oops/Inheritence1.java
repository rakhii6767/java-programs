package com.oops;

 class Inheritence1 {
	
	void eat() {
		System.out.println("parn class");
	}
}

class Inheritence2 extends Inheritence1{
	
	void sleep() {
		System.out.println("child class inherits proprties from parent class");
	}
	
	public static void main(String[] args) {
		
		Inheritence2 i1  = new Inheritence2() ;
			
		i1.eat();
		i1.sleep();
}
}
