package com.java;

import java.util.Scanner;

public class Checkprime {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int a = sc.nextInt();
		
		int count = 0;
		

		for (; a>0 ; a = a / 10) {
			int digit = a % 10;
			if (digit % 2 == 0) {
				count++;

			}

		}
		System.out.println("even coun" + count);


	}

}
