package com.cndtnl;

import java.util.Scanner;
//perform calculator

public class Conditional10 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int a1 = sc.nextInt();
		System.out.println("enter another number");
		int a2 = sc.nextInt();
		System.out.println("ener operator");
		char operator = sc.next().charAt(0);
		
	switch (operator) {
	case '+': System.out.println((a1+a2));
			  break;
	case'-':System.out.println((a1-a2));	
	      break;
	case'*':System.out.println((a1*a2));{
		System.out.println(a1%a2);
		
	}
	}
		
	}
	

}
