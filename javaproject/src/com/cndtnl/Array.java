package com.cndtnl;
import java.util.Scanner;
// total marks ...produc of ,marks
public class Array {

	public static void main(String[] args) {
		int [] arr= {10,20,30,40,50};
		int totalmarks=0;
		int product=1;
		for(int i=0;i<arr.length;i++) {
			totalmarks+=arr[i];
			product*=arr[i];
			
		}
		
		System.out.println(product);
		System.out.println(totalmarks);
		
		
		
		

	}

}
