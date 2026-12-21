package com.java;

public class Ternaryoperaor {

	public static void main(String[] args) {
		int a=100;
		int b = 200;
		int c=250;
		int max =(a>b &&a>c)?a:
				(b>a &&b>c)?b:
				c;
		System.out.println("max:" + max);
						
	}

}
