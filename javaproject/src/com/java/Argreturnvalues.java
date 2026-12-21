package com.java;

public class Argreturnvalues {    // Arg   + returnvalues 
	
	int both(int price,int quantity) {  // calculae price and quanity
		return  price* quantity;
	}

	public static void main(String[] args) {
		Argreturnvalues a = new Argreturnvalues();            // instance
	int i1 = a.both(250,4);  //
	System.out.println(i1);

	
}
	
}