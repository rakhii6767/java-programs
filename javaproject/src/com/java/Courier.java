package com.java;

public class Courier {
	//instance
	String customername;
	int courierid;
	String source;
	 String destination ;
	 int weight;
	 int deliveryamount;
	//static
	 static int totalcouriers ;
	 static int totalweight ;
	 static int totalamountcollected;
	 static int priceperkg  =100;
	 
	 //static block 
	 
	 static {
		 System.out.println("welcome to quickship courier!");
	 }
	 //method & calculate
	 void bookcourier() {
		 deliveryamount  =weight * priceperkg;
		 totalcouriers  = totalcouriers++;
		 totalweight= totalweight + weight;
		 totalamountcollected = totalamountcollected + deliveryamount;
		   
		 System.out.println("successfully booked");
	 }
	  // displaydetails instance
	  void displaycourierdetails() {
		  System.out.println(" customername:" +  customername);
		  System.out.println("courierid:" + courierid);
		  System.out.println(" source:" + source);
		  System.out.println("destination:" + destination);
		  System.out.println(" weight:" + weight);
		  System.out.println("deliveryamount:" + deliveryamount);
	  }
	  // static display details
	   static void displaytodayscollections() {
		   System.out.println("totalcouriers:" + totalcouriers);
		   System.out.println(" totalweight :" + totalweight );
		   System.out.println(" totalamountcollected: " + totalamountcollected);
		 
	   }
	    
	public static void main(String[] args) {
		 //object 
		
		 Courier c1 = new  Courier();
		 c1.customername ="rakhii";
		 c1 .courierid =5;
		 c1.source="xyz";
		 c1.destination="warangal";
		 c1.weight = 5;
		  c1.bookcourier();
		  c1.displaycourierdetails();
		  
		  
		  Courier c2 = new  Courier();
			 c2.customername ="papa";
			 c2 .courierid =4;
			 c2.source="xyz";
			 c2.destination="hyd";
			 c2.weight = 5;
			  c2.bookcourier();
			  c2.displaycourierdetails();
		   
	} 
	

}
