package com.java;

public class Exception3 {

	public static void main(String[] args) {
	
		System.out.println("main method stared");
		String s1 ="rakhii";
		System.out.println(s1.length());
		String s2 = "papa";
		System.out.println(s2.length());
		String s3 ="null";
		System.out.println(s3.length());
		try {
		String s4 = null;
		System.out.println(s4.length());
		}
		catch(NullPointerException e) {
			e.printStackTrace();
		}
		System.out.println("main method ended");
		
		
	}

}
