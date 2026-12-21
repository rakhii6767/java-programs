package com.cndtnl;
import java.util.Scanner;
// is  armstrong number'153= 3 digits so ..1power 3 +5 p 3 + 3 p 3 =153
//153=153(armstrong number)
//(is = true / false)



public class Loops14 {


static boolean isarmstrong(int n ) {
	boolean status = true;
	 int sop=0;
	 int temp = n;
	 while(n>0) {
		 int r=n%10;
		 sop=sop+r*r*r;
		 n=n/10;	 
	 }
	 if(sop==temp) {
		 System.out.println("armsrong number");
	 }else {
		 System.out.println("not a armsrong muber");
		 
	 }
	return status;
}
	

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter A NUM");
		int n = sc.nextInt();
		isarmstrong(n);		
	

	}
}



