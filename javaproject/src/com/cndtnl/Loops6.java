package com.cndtnl;
import java.util.Scanner;

// factorial -> 5!=5x4x3x2x1=120
public class Loops6 {
	
	static void factorial(int n) {
		int fact =1;
		 for( int i=n;i>=1;i--) {
			 fact=fact*i; 
		 }
	
		 System.out.println(fact);
	}
	

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("ener a number");
		int n = sc.nextInt();
		
		factorial(n);

	}

}
