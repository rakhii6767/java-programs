package com.java;

import java.util.Scanner;

public class Zoomca1r {
	int days;

	static {
		System.out.println("welcome to zoom car rentals");
	}

	static String getcompanyname() {
		return " Zoomcarrentals";
	}

	static int dailyrentals() {
		return 1500;
	}

	int baserentalcars() {
		return days * dailyrentals();
	}

	static int insurance() {
		return 500;
	}

	int totalcost() {
		return baserentalcars() + insurance();

	}

	public static void main(String[] args) {
		Zoomca1r z1 = new Zoomca1r();

		Scanner sc = new Scanner(System.in);
		System.out.println("enter the num days:");
		z1.days = sc.nextInt();
		System.out.println("company name:"+ getcompanyname());
		System.out.println("per day ren " + dailyrentals());
		System.out.println("insurence:" + insurance());
		System.out.println("perday price:" + z1.baserentalcars());
		System.out.println("total cost:" + z1.totalcost());
		sc.close();

	}

}
