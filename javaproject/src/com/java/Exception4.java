package com.java;

public class Exception4 {

	public static void main(String[] args) {
	System.out.println("main mehod stared");
	 int[]array = new int [6];
	 array[0] =61;
	 array[1]= 62;
	 array[2]=63;
	 array[3]=64;
	 array[4]=65;
	 array[5]=66;
	 try {
	 array[6]=67;
	  
	}catch(ArrayIndexOutOfBoundsException e) {
		e.printStackTrace();
		System.out.println("main mehod end");
		 
	 } finally {
		 System.out.println("finall executed");
	 }
	 

	}
}
	 
	
	
	

	
	
	
	 

	 
	

	
	

	


