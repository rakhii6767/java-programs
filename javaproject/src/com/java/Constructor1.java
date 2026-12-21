package com.java;

public class Constructor1 {
	int age;
	String name;
// alant constructor lwedu so defaul cinsrtrctor
	Constructor1() {
		age = 101;
		name = "rakhii";
	}

	public static void main(String[] args) {
		System.out.println("main mehod stared");
		Constructor1 c1 = new Constructor1();
		int c =c1.age;
		System.out.println(c);
		String d = c1.name;
		System.out.println(d);
	}

}
