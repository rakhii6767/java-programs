package com.cndtnl;
// find factors of given numbor ..ex..12=1,2,3,4,6,12  o/p
// starts with  and 1
//ah number tho remndr 0 ravali
import java.util.Scanner;

public class Loops3 {
	
	static void factors(int n) {
		
		for(int i=1;i<=n;i++) {
			if(n%i==0) {
				System.out.println(i);
			}
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int n = sc.nextInt();
		
		factors(n);

		
		

	}

}
