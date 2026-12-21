package com.java;

public class Method5 {
	static int largest(int a,int b,int c) {
		if(a>b & a>c) {
			return a;
		}
		else if (b>c) {
			return b;
		}
		else {
			return c;
			
		}
	}
	

	public static void main(String[] args) {     // largest of 3 numbers
		
	int i1 =  largest(25,89,47);
	System.out.println(i1);

	}

}
