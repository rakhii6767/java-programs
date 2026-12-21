package com.java;

public class Count {
	static int count =0;
	
	void demo(){
		count++;
	}

	public static void main(String[] args) {
		Count d1 = new Count ();
		Count d2 = new Count();
		Count d3 = new Count();
		d1.demo();
		d2.demo();
		d3.demo();
		System.out.println("number of obj :" + count);
		

	}

}
