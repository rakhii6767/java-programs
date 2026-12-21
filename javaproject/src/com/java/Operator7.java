package com.java;

public class Operator7 {
	
	// unary operator { + , _ , ++, _ _ }

	public static void main(String[] args) {
		int a = 10 ;
		int b = 20;
		
		System.out.println(+a);//10
		System.out.println(-b);//-20
		                                    ///// updatd valu use
		System.out.println(++a);//10+11 = 11
		System.out.println(a++);//12
		System.out.println(--a);//11
		System.out.println(a--);//10
		
		System.out.println(++b);//20+1 =21
			System.out.println(++b);//22
			System.out.println(b++);//23
			System.out.println(--b);//22
			System.out.println(b--);//21
			
			 System.out.println( "a valu is " + a);
			 System.out.println(" b value is " + b);
		

	}

}
