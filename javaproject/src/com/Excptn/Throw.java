package com.Excptn;

public class Throw {

	public static void main(String[] args) {
		int balance = 12677;
		int withdraw = 13000;
		
		if( withdraw > balance ) {
			throw new ArithmeticException(" insufficent bALANCE ");
		}
		
	System.out.println(" withdraw sucssfull");
		
	}
		
	}


