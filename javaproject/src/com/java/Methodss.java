package com.java;

public class Methodss {
	void calculategrade() {
		int n =99;
		if (n>=90) {
			System.out.println("grade a");
		}else if(n>=75) {
			System.out.println("grade b");
		}else if(n>=60) {
			System.out.println("grade c");
		}else {
			System.out.println("grade d");
		}
	}

	public static void main(String[] args) {
		
		Methodss m1 = new Methodss();
		
		m1.calculategrade();

	}

}
