package com.oops;

class Methodoverload {
	void add(int a, int b) {
		System.out.println(a + b);
	}

	void add(int a, int b, int c) {
		System.out.println(a + b + c);

	}

	public static void main(String[] args) {
		 Methodoverload m1 = new  Methodoverload();
		 m1.add(1, 60);
		 m1.add(1, 20, 03);

	}

}
