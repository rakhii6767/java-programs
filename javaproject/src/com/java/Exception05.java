package com.java;

public class Exception05 {

	public static void main(String[] args) {
	System.out.println("main method stared");
	String s1="sumathi";
	System.out.println(s1.length());
	System.out.println(s1.charAt(1));
	System.out.println(s1.charAt(4));
	try {
	System.out.println(s1.charAt(8));
	}
	catch(StringIndexOutOfBoundsException e) {
		e.printStackTrace();
		System.out.println("main mehod middle");
	}
	finally {
		System.out.println();
	}


	}

}
