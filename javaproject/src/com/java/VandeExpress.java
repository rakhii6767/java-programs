package com.java;

public class VandeExpress {
	
 String passengername;
 int age ;
 String source;
 String destinaion;
 int numberoftickets;
 //calculation
 static int totalticketbought = 0;
 static int toatalamount = 0;
 static int price = 500;
 // static block
 static {
	 System.out.println("Welcome to vande Exress thanks you for choosing us ");
 }
	 //method
 void bookticket() {

	    totalticketbought = totalticketbought + numberoftickets;

	    toatalamount = toatalamount + (numberoftickets * price);

	    System.out.println("Amount : " + (numberoftickets * price));
	 
	}
	  
	
 
  void displaybookingdetails() {
	  System.out.println("passengername:" + passengername);
	  System.out.println("age:"+ age);
	  System.out.println("source:" + source);
	  System.out.println("destinaion:" + destinaion);
	  System.out.println("numberoftickets:"+numberoftickets);
  }
    // static method 
  static void ticketcounter() {

	    System.out.println("totalticketbought : " + totalticketbought);

	    System.out.println("totalamount : " + toatalamount);
	} 
	
	public static void main(String[] args) {
	
		//object
		
		VandeExpress v1 =new VandeExpress();
		v1.passengername ="rakhii";
		v1. age = 21;
		v1. source ="xyz";
		v1.destinaion = "warangal";
		 v1.numberoftickets = 5;
		   
		 
		 VandeExpress v2 =new VandeExpress();
		 v2.passengername ="zzz";
			v2. age = 21;
			v2. source ="xyz";
			v2.destinaion = "hyd";
			 v2.numberoftickets = 3;
			  
			 
 v1.bookticket();
			 v1.displaybookingdetails();
			 v2.bookticket();
			 v2.displaybookingdetails();

	}

}
