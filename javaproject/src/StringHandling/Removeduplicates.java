package StringHandling;

import java.util.Scanner;

public class Removeduplicates {

	public static void main(String[] args) {

		Scanner Sc = new Scanner(System.in);

		System.out.println(" enter a string ");
		String sr = Sc.next();

		String dpl = "";

		for (int i = 0; i < sr.length(); i++) {
			char c1 = sr.charAt(i);

			if (dpl.indexOf(c1) == -1) {
				dpl = dpl + c1;

			}

		}
System.out.println(dpl);
	}

}
