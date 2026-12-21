package com.oops;

public class Intervels {

	public static void main(String[] args) {
	int a [][ ]= {
			{ 1,6},
			{2,5},
			{0,2},
			{4,5}
	};
	for (int i=0;i<a.length;i++ ) {
		int  var =0;
		for (int j=i+1;j<a.length;j++) {
			
			if (a[i][0]<=a[j][1] &&
					a[j][0]<=a[i][1]) {
		
			var=1;
			break;
			}
	}
		System.out.println(var);		
	  }
	}
	
}
	

	


