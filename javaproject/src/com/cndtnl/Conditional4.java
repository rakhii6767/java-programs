package com.cndtnl;

import java.util.Scanner;

public class Conditional4 {
	// greayest of two numbers

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("entter a number");
		int s1 = sc.nextInt();
		System.out.println("entter a number");
		int s2 = sc.nextInt();

		if (s1 > s2) {
			System.out.println("s1 is greater");
		} else if (s1 < s2) {
			System.out.println("s2 is greater");

		} else {
			System.out.println(" both are equal");
		}

	}

}
