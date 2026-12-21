package com.Excptn;

public class Catchmultiple {
	
	
	public static void main(String[] args) {
	try {	 int a =10;
		int b =0;
		int c =(a/b);
		System.out.println(c);
		
		int []arr = {10,20,30};
		
		System.out.println(arr[6]);}
	
	catch( ArithmeticException exception) {
		System.out.println(" arhemic xcptn");
	}
	
	
		

		
	}

}
