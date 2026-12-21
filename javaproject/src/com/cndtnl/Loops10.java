package com.cndtnl;

// prime check from 1 to 10 
import java.util.Scanner;

public class Loops10 {
	static boolean checkprime(int n) {
		boolean status = true;
		if(n==0||n==1) {
			return false;
		}
		
	
	
	for (int i =2; i<n;i++) {
		if(n%i==0) {
			status = false;
			break;
		}
	}
			return status;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter A NUM");
		int n = sc.nextInt();
		
		for(int i =0;i<=10;i++) {
		if(checkprime(i)) {
		System.out.println(i);
		}
		}
	}
	}
		
		
		


	


