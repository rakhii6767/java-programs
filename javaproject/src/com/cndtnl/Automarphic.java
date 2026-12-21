package com.cndtnl;
import java.util.Scanner;



public class Automarphic {
	static void auto(int n) {
		 int s = n *n;
		  int r = s%10;
		  if(n==r) {
			  System.out.println("automarphivc");
		  }else {
			  System.out.println("not an automarphic");
 
		  }
		 
		 
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter A NUM");
		int n = sc.nextInt();
		  auto(n);
		

	}

}
