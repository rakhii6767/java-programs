package com.cndtnl;

import java.util.Scanner;

public class Loops8 {
//FIBONANCE SERIES ...0..1... DEFAULT VALUES 
	//..0+1=1....1+1=2  ,,3,5,8,13,21....

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter A NUM");
		int n = sc.nextInt();
		
		int n1 = 0;
		int n2 =1;
		int n3 =0;
		for (int i=0; i<=n;i++) {
			n3=n1+n2;
			System.out.println(n3);
			n1=n2;
			n2=n3;
		}

	}

}
