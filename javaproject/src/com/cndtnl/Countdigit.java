package com.cndtnl;

import java.util.Scanner;

public class Countdigit {
	static void digit(int n ) {
		int count = 0;
		while(n>0) {
			n=n/10;
			count++;
		}
		
		System.out.println(count);
		
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter A NUM");
		int n = sc.nextInt();
		digit(n);

	}

}
