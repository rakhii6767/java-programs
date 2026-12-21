package com.cndtnl;

// min and max from a number 
public class Array2 {

	public static void main(String[] args) {
		int[] number = { 100, 20, 40, 50, 80 };

		int min = number[0];
		int max = number[0]; // first lement tho anniin chck ceyli

		for (int i = 1; i < number.length; i++) {
			if (number[i] < min) {
				min = number[i];
			}
			if(number[i]>max) {
				
				max=number[i];
			}
		}
			System.out.println(min);
			System.out.println(max);

		}

	}


