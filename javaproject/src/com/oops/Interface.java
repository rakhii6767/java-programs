package com.oops;

interface animal {

	public abstract void sound();

	public abstract void sleep();
}

class Dog implements animal {

	@Override
	public void sound() {
		System.out.println("dogs sounds bow bow");

	}

	@Override
	public void sleep() {
		System.out.println("dogs slepp in day");

	}
}

class cat implements animal {

	@Override
	public void sound() {
		// TsysoODO Auto-generated method stub
		System.out.println("cat sleee at night");

	}

	@Override
	public void sleep() {
		// TODO Auto-generated method stub
		System.out.println("cat sounds mow mewo");

	}

}

public class Interface {

	public static void main(String[] args) {

		Dog d1 = new Dog();
		d1.sound();
		d1.sleep();
		cat c1 = new cat();
		c1.sound();
		c1.sleep();

	}

}
