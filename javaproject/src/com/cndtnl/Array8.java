package com.cndtnl;
import java.util.Arrays;
// selecion sort  ..selects he first number small ansd swaps it

public class Array8 {

	public static void main(String[] args) {
		int[] a = { 20, 10, 2, 4, 89, 29 };
		for (int i = 0; i < a.length; i++) {
			int min = i;
	    for (int j = i + 1; j < a.length; j++) {
			  if (a[j] < a[min]) {
					min = j;

				}

			}
			
			int temp=a[i];
			a[i]=a[min];
			a[min]=temp;
			
		}
		System.out.println(Arrays.toString(a));

	}

}
 