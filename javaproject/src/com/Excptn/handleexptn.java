package com.Excptn;

public class handleexptn {

	public static void main(String[] args) {
		try {
			String s = null;
			System.out.println(s.length());
		} catch (NullPointerException e) {
			e.printStackTrace();
		}
		System.out.println("null pointer ended");
 
	}
	
	

}
