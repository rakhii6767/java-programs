package com.java;

import java.util.Scanner;

public class Multiplication {

	static void table(int n1, int n2) {
		for (int i = 1; i <= n2; i++) {
			System.out.println(n1 + "x" + i + "=" + (n1 * i));
		}
		System.out.println();
		System.out.println("***********************************");
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a multiplication number");
		int n1 = sc.nextInt();
		System.out.println("enter a multiplication number");
		int n2 = sc.nextInt();

		table(n1, n2);

	}

}
