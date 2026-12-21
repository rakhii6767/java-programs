package com.cndtnl;
//digit sum by while 123
import java.util.Scanner;

public class Loops12 {
	static int countdigit(int n) {
		int count = 0;
		while(n>0) {
			n=n/10;
			count++;
		}
		
		return count;
		
	}
	
	
	static int digitsum(int n) {
		int sum=0;
		int r =0;
		while(n>0) {
			 r =n%10;//3
			 n=n/10;//12 untadi
			 sum = sum +r;
		}
		
		return sum;
		
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter A NUM");
		int n = sc.nextInt();
		
		 int s =digitsum(n);
		System.out.println( "digit sum is "+s);
		 int d =countdigit(n);
		 System.out.println("digit count is" +d);
		
		
	}

}
