package StringHandling;

import java.util.Arrays;
import java.util.Scanner;

public class Anagram {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner (System.in);
		
		System.out.println(" enter a first string");
		String str1 = sc.next();
		
		System.out.println(" enter a second string");
		String str2 = sc.next();
		
		if ( str1.length()!=str2.length()) {
			System.out.println("given string is a not a anagaram");
		}else {
			
			 char[]c1   = str1.toCharArray();//cat
			 char[]c2   = str1.toCharArray();// c   a   t
			 
			 Arrays.sort(c1);
			 Arrays.sort(c2);
			 
			 if( Arrays.equals(c1, c2)) {
				 System.out.println(" given srinfg is anagram");
			 }else {
				 
				 System.out.println("  givn not a anagram");
			 }
				 
			 
			 
			
		}
		

	}

}
