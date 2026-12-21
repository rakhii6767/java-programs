package com.java;

public class Exception1 {

	public static void main(String[] args) {
	System.out.println("main method started");
	try {     // 
	int a =10;
	int b =0;
	int c = a/b;    // here exception so use try
	System.out.println(c);
	}
	catch(ArithmeticException e) {   // try lo xcetion so use catch
	e.printStackTrace();
	}
	System.out.println("cannot dividd by zero");// 10 cannot divided by zero 
	
	System.out.println("main method ended");
	}

}
