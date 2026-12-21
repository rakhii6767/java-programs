package StringHandling;

import java.util.Scanner;

//charcras,,,//vowelas//consonts//dgits
public class Vowels {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("enter a sentence"); // java
		String s1 = sc.next().toLowerCase();
		
		
		int countch =0;
		int countv=0;
		int countcons=0;
		int digit=0;
		
		for(int i=0; i<s1.length();i++) {
			  char c1 =s1.charAt(i);//j   a  v   a
			  
			  if (c1 >= 'a' && c1 <= 'z') {
				    countch++;

				    if (c1 == 'a' || c1 == 'e' || c1 == 'i' || c1 == 'o' || c1 == 'u') {
				        countv++;
				    } else {
				        countcons++;}
			  } else if (Character.isDigit(c1)) {
				        digit++;
				    }
				}  
		  
			  		  

		System.out.println("characer count is :" + countch);
		System.out.println("vowels count is :" + countv);
		System.out.println("consonents count is :" + countcons);
		System.out.println("digit count is :" + digit);
	}
	

}
