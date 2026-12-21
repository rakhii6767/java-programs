package com.cndtnl;
 import java.util.Arrays;
      // inserton sort ... compars 2nd eelment with 1st elemnt ..stats wi second elemnt

public class Array9 {
	

	public static void main(String[] args) {
		int[]arr= {5,1,6,2,4,3};
		
		for(int i=1;i<arr.length;i++) {
			int temp =arr[i];//1 value
			int j =i;//1 index
			
			while( j>0&&arr[j-1] >temp) {
				arr[j]=arr[j-1];
				j=j-1;
			}
				
				arr[j]=temp;
			}
		
		System.out.println(Arrays.toString(arr));
		
	}

}
