package com.cndtnl;

import java.util.Scanner;
// prime number by take array from console

public class Array3 {

	static void prime(int n) {
		int count = 0;
		for (int i = 1; i<= n; i++) {
			if (n % i == 0) {
				count++;
			}
			if (count == 2) {
				System.out.println("prime");
			} else {
				System.out.println("no a prime");

			}

		}

	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the size of array");
		int size = sc.nextInt();// size store so use size same down
		int[] arr = new int[size];// ex..5(
		System.out.println("ener the array elements");
		for (int i = 0; i < size; i++) {
			arr[i] = sc.nextInt();
		}

		
	}

}
