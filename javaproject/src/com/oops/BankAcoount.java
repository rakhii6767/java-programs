package com.oops;

public class BankAcoount {
	
	private  String accountholdername;
	private int balance;
	
	
	 public void  SetAccountholdername(String accountholdername ) {
		 this.accountholdername = accountholdername;

	 }
	 
	 public String GetAccountholdername() {
		 return accountholdername;
	 }
	 
	 public void  Setbalance( int  balance) {
		 this.balance= balance;
		 
	 }
	 public int GetBalance() {
		 return  balance;
	 }
	 
	 

}
