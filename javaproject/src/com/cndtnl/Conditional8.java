package com.cndtnl;

import java.util.Scanner;

public class Conditional8 {
	//Write a Java program to check whether a person is eligible to vote. If the age is 18 or above, check whether the person has a voter ID.

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("entter age");
		int age = sc.nextInt();
		System.out.println(" do you have voter id required ");
		boolean  voterid = sc.nextBoolean();
		
		if (age>18) {
			if (voterid==true ) {
				System.out.println("eligible for vote ");
			}else {
				System.out.println("voter d required");
			}
		}else {
			System.out.println(" not eligible");
		}

	}
}
