package com.cndtnl;

import java.util.Scanner;
//34675..reverse..
public class Loops13 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter A NUM");
		int n = sc.nextInt();
		
		int reverse =0;
		while(n>0) {
			int digit = n%10;//..5
			reverse =reverse *10 + digit;//0x10+5
			n= n/10;//3467
		}
System.out.println(reverse);
	}

}
