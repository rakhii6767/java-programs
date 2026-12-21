package com.cndtnl;

// array with strig 3 rows 2 coloumns
public class Array5 {

	public static void main(String[] args) {
		String[][] names = new String[3][2];
		names[0][0] = "rakhii";
		names[0][1] = "papa";
		names[1][0] = "dimpu";
		names[1][1] = "don";
		names[2][0] = "rsandy";
		names[2][1] = "shalnii";
		for (int i = 0; i < names.length; i++) {
			for (int j = 0; j < names[i].length; j++)
				System.out.print(names[i][j] + " ");

			System.out.println();

		}

	}

}
