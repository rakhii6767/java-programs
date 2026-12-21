package com.cndtnl;

import java.util.Scanner;

// perfect number...6=1+2+3(factors)...6==6...so perfect
public class Loops4 {
	
	static void isperfect(int n) {
		int sum=0;
		for( int i=1; i<n;i++) {
			if (n%i==0) {
				System.out.println(i);
				sum = sum+i;
		}
		}
		
	
	if(sum==n) {
		System.out.println("perfect number");
	}else {
		System.out.println("not a perfect number");
	}
		
	}
	
	

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int n = sc.nextInt();
		
		isperfect(n);

	}

}
