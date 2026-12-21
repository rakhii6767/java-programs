package com.java;

import java.util.Scanner;

//31573 even position sum,=3+5+3=11
public class Evenposition {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int n = sc.nextInt();

		int p = 0;
		int sum = 0;
		while (n > 0) {
			int digit = n % 10;
			if (p % 2 == 0) {
				sum += digit;
			}
			p++;
			n = n / 10;

		}
		System.out.println("sum is :" + sum);

	}
}
