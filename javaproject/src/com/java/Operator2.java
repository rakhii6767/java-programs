package com.java;
import java .  util.Scanner;

public class Operator2 {
	int BODMAS ( int a ,int b , int c) {
		 int bod = a+b*c;
		 return bod;
		
	}

	public static void main(String[] args) {
		System.out.println("man methid sared");
		
		Scanner sc = new Scanner (System.in);
		System.out.println("enter a fisrst numbr");
		int badmas = sc.nextInt();
		System.out.println("enter second number");
		int bds = sc.nextInt();
		System.out.println("enter hird numbr");
		int f1 =  sc.nextInt();
		
		 Operator2 o2 = new  Operator2();
		 int fuck = o2.BODMAS(badmas, bds, f1);
		 System.out.println( "anser is " + fuck);
		
		
		
		
		
		
		

	

	}

}
