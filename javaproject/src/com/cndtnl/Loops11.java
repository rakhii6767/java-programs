package com.cndtnl;
//sum of the digit..2345
public class Loops11 {

	public static void main(String[] args) {
		int count =0;
		int sum =0;
		int n = 2345;
		for (int i =0;i<n; n=n/10) {
		int r=n%10;
		sum = sum +r;
		count++;
		}
		System.out.println(sum);
		System.out.println(count);
		
	}
}
		