package com.cndtnl; // JACKED ARRAY 
                    // EACH ROWW HAS DIFFEREN COLOUMNS

public class Array6 {

	public static void main(String[] args) {
		int[][]Baby = new int [3][];           // 3 rows//012 index so use this to coloumns
		 Baby [0]=new int [4];
		 Baby[1] =new int [2];
		 Baby[2]= new int [3];
		 
		 for(int i=0;i<Baby.length;i++) {
			 for(int j=0;j<Baby[i].length;j++) {
				 System.out.print(Baby[i][j] + " ");
			 }
			 System.out.println();
		 }
		
		
		

	}

}
