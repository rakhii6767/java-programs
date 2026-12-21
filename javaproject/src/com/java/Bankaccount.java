package com.java;

public class Bankaccount {
	int accoutnumber;
	String accountholdername;
	double balance;
	String  branch;
	
	Bankaccount (int accoutnumber, String accountholdername, double balance,String  branch){
		this.accoutnumber = accoutnumber;
		this.accountholdername = accountholdername;
		this.balance = balance;
		this.branch =branch;
	}
	Bankaccount(Bankaccount b){
		this.accoutnumber = b.accoutnumber;
		this.accountholdername = b.accountholdername;
		this.balance =b.balance ;
		this.branch = b.branch;
	}
	
	void displayaccountdeails() {
		System.out.println("accoutnumber:" + accoutnumber);
		System.out.println("accountholdername:" + accountholdername);
		System.out.println("balance:" + balance);
		System.out.println("branch:" + branch);
	}
	
	public static void main(String[] args) {
		Bankaccount b1 = new Bankaccount( 123,"sasi",10000987,"ece");
		Bankaccount b2=new Bankaccount(224,"ru",1234579,"ryu");
		System.out.println("original bankaccount:"  );
		b1.displayaccountdeails();
		System.out.println("changeaccoun number");
		b2.displayaccountdeails();
		
		
	}

}
