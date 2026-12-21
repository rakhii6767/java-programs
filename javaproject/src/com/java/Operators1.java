package com.java;
import java .util.Scanner;

public class Operators1 {
	// addition
	int arthematic(int x,int y) {
		int sum =x+y;
		return sum;
	}
	// substraction
	int substract (int a,int b) {
		int sub = a-b;
		return sub;
	}
	
	double multiply (float c,double d) {
		double mul =c*d;
		return mul;
	}
	float modulus (int a,int b) {
		float mod = a%b;
		return mod;
	}
	
	int division (short d,short f) {
		int div =d/f;
		return div;
	}
	
	
	
	

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System .in);
		System.out.println("enter firstb a number");
		int addition = sc.nextInt();
		
		System.out.println("enter a second numbr");
		int addition2 =sc.nextInt();
		//object
		 Operators1 o1 = new  Operators1 ();
		 //call addiion
		 int sum = o1.arthematic(addition, addition2);
		 System.out.println( "sum is" +sum);
		 //call subsracion
		 int sub =o1.substract(addition, addition2);
		 System.out.println( " sub is " +sub);
		 //call multlocartion
	 double mult= o1.multiply(addition, addition2);
	 System.out.println("multiplyis " + mult);
	 //call modulus
	 float m = o1.modulus(addition, addition2);
	 System.out.println("mod is " + m);
	 // div
	 int divi = o1.division(addition, addition2);
	 System.out.println( " division is "+divi);
		 
		 
		
		 
		 
		 
				 
		
		
		

		
		

		 
		
		

		


	}
	private int division(int i, int j) {
		// TODO Auto-generated method stub
		return 0;
	}

}
