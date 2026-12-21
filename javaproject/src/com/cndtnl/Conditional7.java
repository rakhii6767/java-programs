package com.cndtnl;

import java.util.Scanner;

public class Conditional7 {
	//Write a Java program to check whether a number is positive. If it is positive, check whether it is even or odd.

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("entter a number");
		int n = sc.nextInt();
		
		if( n>0) {
			if(n%2==0) {
				System.out.println("  positive even");
			}else {
				System.out.println(" posiive odd");
			}			
		} else {
			System.out.println("not a numbr");
		}

	}

}
