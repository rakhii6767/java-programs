package com.cndtnl;

// 2d ...rows and coloumns data stores
public class Array4 {

	public static void main(String[] args) {
		int[][] marks = new int[3][3];
		marks[0][0] = 100;
		marks[1][1] = 200;
		marks[2][2] = 300;
		for (int i = 0; i < marks.length; i++) {
			for (int j = 0; j < marks[i].length; j++) {
				System.out.print(marks[i][j]  +  " ");  
			}
			System.out.println();

		}

	}

}
