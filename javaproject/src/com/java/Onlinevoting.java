package com.java;
import java. util.Scanner;


public class Onlinevoting {

	public static void main(String[] args) {
		System.out.println( " main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your age");
		int age= sc.nextInt();
		if(age<=18) {
			System.out.println("not eligible");
		} else {
			System.out.println("gender");
			char gender =sc.next().charAt(0);
			
			if(gender!='f' && gender!='m') {
				System.out.println("not eligible");
			} else {
				System.out.println("enter voter id number");
			}
			int voterid = sc.nextInt();
			System.out.println("candidae otions");
			System.out.println("1.rakhi");
			System.out.println("2.navadeep");
			System.out.println("3.dillsri");
			System.out.println("4. peddhi");
			System.out.println(" press any option");
			int option = sc.nextInt();
			if(option ==1) {
				System.out.println("voter is captured for rakhii");
			}else if(option ==2){
				System.out.println(" voter is captured for navadeep");	
			}else if(option ==3) {
				System.err.println("voter is captured for dillisri");
			}else if (option ==4) {
				System.out.println("voter is captured for peddhii");
			} else {
				System.out.println("thanks for voting to nota");
			}
			
		}
		
		
		

	}

}
