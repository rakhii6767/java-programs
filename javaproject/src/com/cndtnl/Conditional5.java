package com.cndtnl;

import java.util.Scanner;

public class Conditional5 {
	//Write a Java program to check whether a year is a leap year.
	
	// year %400==0( leap yrar)|| year %4 ==0
	//year%100== not leapyear
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("entter a number");
		int year  = sc.nextInt();
		
		if (year%400==0 ) {
			System.out.println("year is lap yera");
		}else if (year%100==0) {
			System.out.println("not a leap yrar");
		}else if(year%4==0) {
			System.out.println("its  LEAP yar");
		}else {
			System.out.println("not LeaP YEAR");
		}
		
		

		
		
		

	}

}
