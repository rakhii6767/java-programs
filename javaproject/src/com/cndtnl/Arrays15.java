package com.cndtnl;
import java .util.Scanner;

public class Arrays15 {
	static void rotatorylefttorght(int []arr, int l ) {
		l=l%arr.length;
		int start =0;
		int end = arr.length-1;
		
		reversearray(arr,start,l-1);
		reversearray(arr,l,end);
		reversearray(arr,start,end);
			
	}
	static void reversearray(int [] arr,int start,int end) {
		int temp =0;
		while( start<end) {
			temp=arr[start];
			arr[start]=arr[end];
			arr[end]=temp;
			start++;
			end--;
			
		}
	}

	public static void main(String[] args) {
		System.out.println(" main mehod started");
		int []arr= {10,20,30,40,50};
		Scanner sc = new Scanner(System.in);
		System.out.println("enter array of elements rotation");
		int l = sc.nextInt(); 
		
		rotatorylefttorght(arr,l);
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i] +" ");
		}
		
	}

}
