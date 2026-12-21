package com.java;

public class Employe {
	//instance
	 String employename  ;
	 int employeid;
	 String designation;
	 String deparment;
	 int salary;
	 String remotelocation;
	 // static
	 static String comapanyname="suntech solutions";
	 static String companylocation ="hitech city";
	 //satic block
	 static {
		 System.out.println(" welcome to suntech solutions ! ");
		 System.out.println("employe HRMS portal");
	 }
	 //method
	 void displayemployedetaiils() {;
	 System.out.println(" employename:" +  employename);
	 System.out.println(" employeid:" + employeid);
	 System.out.println("designation " + designation);
	 System.out.println(" deparment:" + deparment);
	 System.out.println("salary:" + salary);
	 System.out.println("remotelocation:" + remotelocation);
	 
	 }
	  void pramoteempploye() {
		   designation = "senior software " ;
		   System.out.println("empploye pramoted to: " + designation);
	  }
	  void updatesalary() {
		   salary = salary + 500;
		   System.out.println("updatesalary to:" + salary);
	  }
	  void updateemployelocation() {
		  remotelocation = "hyderabad";
		  System.out.println("remotelocation:" + remotelocation );
		  
	  }
	
	public static void main(String[] args) {
	//object
		Employe e1 =new Employe();
		e1.employename = "rakhii";
		e1.employeid = 18;
		e1 .designation ="junior sofware";
		e1.deparment ="xyz";
		e1.salary = 18000;
		e1.remotelocation ="warangal";
		  
		e1.displayemployedetaiils();
		e1.pramoteempploye();
		e1. updatesalary();
		e1.updateemployelocation();

	}

}
