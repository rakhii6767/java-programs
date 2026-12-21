package com.Excptn;
import java.util.Scanner;

public class Excpn2 {

	public static void main(String[] args) {
		System.out.println(" main method sttared");
		
	try {	Scanner sc = new Scanner (System.in);
		System.out.println(" enter a number");
		int a = sc.nextInt();
		System.out.println(" ener b number");
		int b = sc.nextInt();
		System.out.println(a/b);}
	catch(ArithmeticException exception) {
		exception.printStackTrace();
	}
	System.out.println(" main mehod endd");
		
		
		
		

	}

}
