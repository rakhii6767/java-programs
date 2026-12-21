package com.cndtnl;

import java.util.Scanner;

// maths table print
//7 x 1 =7
public class Loops5 {
	static void table(int n) {
		for (int i=1;i<=10;i++) {
		System.out.println(n + "x" + i+ "=" +(n*i));
	}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int n = sc.nextInt();
		
		table(n);


	}

}
