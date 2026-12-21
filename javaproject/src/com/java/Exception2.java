package com.java;
import java.util.Scanner;

public class Exception2 {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc =new Scanner(System.in);
		try {
		System.out.println("enter a value");
		int a=sc.nextInt();
		Scanner sc2 =new Scanner(System.in);
		System.out.println("enter b value");
		int b=sc.nextInt();
		System.out.println(a/b);
		} 
		catch(ArithmeticException e){
			e.printStackTrace();  
		}
		
		 
		System.out.println("main method ended");

	}

}
