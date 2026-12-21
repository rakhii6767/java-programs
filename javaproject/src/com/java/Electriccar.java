package com.java;

import com.java.Vechicle.Car;

class Vechiclee {
	String type;

	Vechiclee(String type) {
		this.type = type;
	}

	class Car extends Vechicle {
		String brand;
		int price;

		Car(String type, String brand, int price) {
			super(type);
			this.brand = brand;
			this.price = price;
		}

		public class Electriccar extends Car {
			int batterycaacity;

			Electriccar(String type, String brand, int price, int batterycaacity) {
				super(type, brand, price);
				this.batterycaacity = batterycaacity;
			}

			void display() {
				System.out.println("cartype:" + type);
				System.out.println(" brand:" + brand);
				System.err.println("price:" + price);
				System.out.println("batterycaacity:" + batterycaacity);
			}

		}

	}

	public static void main(String[] args) {
		Electriccar e1 = new Electriccar("rakesh", "navadeep", 250000, 354798);
		e1.display();

	}

}


public class Electriccar {

	public Electriccar(String string, String string2, int i, int j) {
		// TODO Auto-generated constructor stub
	}

	public void display() {
		// TODO Auto-generated method stub
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
