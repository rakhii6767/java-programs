package com.cndtnl;

import java.lang.reflect.Array;

public class Secondmax {

	public static void main(String[] args) {
		int[] arr = { 36, 45, 78, 66, 99 ,81,88};
		int max = Integer.MIN_VALUE;
		int second = Integer.MIN_VALUE;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > max) {
				second = max;
				max = arr[i];
			}
		}
		System.out.println(max);
		System.out.println(second);
	}

}
