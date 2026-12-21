package com.java;

public class Methods4 {     //max 2 num
	int max ( int a, int b) {
		if(a>b) {
			return a;
		}
		else {
			return b;        //instance
		}
	
	}

	public static void main(String[] args) {
		
		Methods4 m1 = new Methods4();
		int i1 =m1.max(45,78);
		System.out.println(i1);
		
	}

}
