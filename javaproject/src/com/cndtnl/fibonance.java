package com.cndtnl;
import java .util.Scanner;

public class fibonance {
	
	static void fibonance1(int n) {
		int n1=0,n2=1;
		
		for( int i=1; i<=n;i++) {
			int sum =n1+n2;
			System.out.println(sum);
			n1=n2;
			n2=sum;
			
		}
		
		
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		System.out.println("enter a number");
		int n =sc.nextInt();
		 
		fibonance1(n); 
	

	}

}
