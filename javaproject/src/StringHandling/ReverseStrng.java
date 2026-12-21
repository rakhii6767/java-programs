package StringHandling;

import java.util.Scanner;

public class ReverseStrng {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner (System.in);
		System.out.println(" enter a name");
		String s1 = sc.next();
		 String Rssr ="";
		 
		 for( int i=0; i<s1.length();i++) {
		 char ch=s1.charAt(i) ;
		 Rssr =ch + Rssr;
		
		 }
		 System.out.print(Rssr);
		if(s1.equalsIgnoreCase(Rssr)){
			System.out.println("the gven name is palndrome");
			
		}else {
			System.out.println("not a alindrome");
		}
	}

}
