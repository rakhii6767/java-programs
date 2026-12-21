package com.cndtnl;

import java.util.Scanner;

public class Conditional6 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("entter cost price");
		int cp = sc.nextInt();
		System.out.println("entter sellng pricw");
		int sp = sc.nextInt();
		
		if( cp>sp) {
			System.out.println("loss" +(cp-sp));
		}else if (sp>cp) {
			System.out.println("profit" + (sp-cp));
		}else {
			System.out.println("no loss no profit");
		}


	}

}
