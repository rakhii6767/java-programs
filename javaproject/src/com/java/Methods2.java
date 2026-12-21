package com.java;
import java.util.Scanner;
public class Methods2 {

	public static void main(String[] args) {
		System.out.println("main method started");
		Methods2 abc=new Methods2();
		Scanner r= new Scanner (System.in);
		System.out.println("enter name");
		String a = r.next();
        System.out.println("enter age");
        int age= r.nextInt();
        System.out.println("studentid");
        int d = r.nextInt(); 
        System.out.println("employeen id");
        byte b = r.nextByte();
        System.out.println(" teacherid"); 
        short s = r.nextShort();
        System.out.println("aadhar");
        long l = r.nextLong();
        System.out.println("heiht");
        float f = r.nextFloat();
        
        

		abc.display( a,age,d,b,s,l,f )	;	
		
	}
 void display(String a,int age,int d ,byte b,short s, long l,float f) {
	 System.out.println(a);
	System.out.println(age);
	System.out.println(d);
	System.out.println(b);
	System.out.println(s);
	System.out.println(l);
	System.out.println(f);
}
}
