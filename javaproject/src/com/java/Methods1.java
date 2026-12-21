package com.java;

class Methods1 {
	int smallestnumber(int a, int b, int c) {
		if (a < b && a < c) {
			return a;
		} else if (b < c) {
			return b;
		} else {
			return c;
		}

	}

	public static void main(String[] args) {
		
		 Methods1 m1 =   new Methods1();
		 int d = m1.smallestnumber(10,70,50);
		 System.out.println(d);
		 

	}

}
