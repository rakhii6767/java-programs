package com.cndtnl;

import java.util.Scanner;

public class Conditional1 {
	// Write a Java program to check whether a number is positive, negative, or
	// zero.

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int n = sc.nextInt();

		if (n > 0) {
			System.out.println("posiitve");
		} else if (n < 0) {
			System.out.println("negative");
		} else {

			System.out.println("zero");
		}
	}

}
