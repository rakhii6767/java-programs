package com.cndtnl;
// sum of the marks + averag marks
public class Arrays1 {

	public static void main(String[] args) {
		int [] marks= {10,20,30,40,50};
		int totalmarks=0;
		int avgmarks=0;
		for(int i=0;i<marks.length;i++) {
			totalmarks=totalmarks+marks[i];
		avgmarks=totalmarks/marks.length;
		}
		System.out.println(avgmarks);
		System.out.println(totalmarks);
	}
	

}
