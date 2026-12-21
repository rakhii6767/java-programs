package com.cndtnl;
// recursion -> caling same method itself insid a method 
// progrm obn  fimd facorial by recursion

import java.util.Scanner;

public class Loop7 {
	
	static int recurion(int n ) {
		if (n==0 || n==1) {
			return 1;
	}

	return n* recurion((n-1)); // 5x4!=120
}
 

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("ener a number");
		int n = sc.nextInt();
		 int dsp = recurion(n);
		 System.out.println(dsp);
		 
	}

}
