package com.java;
import java.util.Scanner;

public class Mehodsss {
// no reurn + wih para by scanner
	int studentid;
	String name;
	
	void info (int studentid,String name) {
		System.out.println(studentid);
		System.out.println(name);
		
	}
	
	public static void main(String[] args) {
		System.out.println("main methid sTarted"); 
		 Scanner sc = new Scanner(System.in);
		 System.out.println("enter studentid");
		 int a = sc.nextInt();
		 System.out.println("name");
		String  b = sc.next();
		 Mehodsss m1 = new  Mehodsss();
		 m1.info( a,b);

	}

}
