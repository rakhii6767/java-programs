package com.cndtnl;
//Check balance

import java.util.Scanner;

//2 → Deposit

//3 → Withdraw

//4 → Exit

public class Conditional11 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int bank = sc.nextInt();
		
		 int balance=5000;
		 
		 switch (bank) {
		 case 1: System.out.println( "balance amount"+ balance);
		 break;
		 case 2: System.out.println("enter dposit amount");{
			 int deposit=sc.nextInt();
		 
			 if (deposit>0) {
				 balance=deposit+balance;
				 System.out.println(" update balanced");
			 }else {
				 System.out.println("invalid balance");
			 }
		 }
			 break;
		 case 3: System.out.println("withdrawamount ");
				 int withdraw = sc.nextInt();
				  if(withdraw>balance) {
					  System.out.println("not enough balance o withdraw");
				  }else {
					  System.out.println("sufficent balance");
				  }
				  break;
				  default:
					  System.out.println("invalid balnce o display");
		 }
		 
	}
}



				 
			 
			 

	
	

