package com.java;

public class Employeebonus {
	//instance
	 String employename;
	 int employeid;
	 int salary;
	int bonus;
	 //static
	 static int totalemployees=100;
	 // method
	 void calculatebonus() {
		 if (salary>=5000) {
			 bonus =salary*10/100;
		 }
		 else if  (salary>=30000) {
			 bonus =salary*05/100;
		 }
		 else {
			 bonus =salary*02/100;
		 }
	 }
	 // displaydetails
	 void displaydetails() {
		 System.out.println("employename:" + employename);
		 System.out.println(" employeid:" +  employeid);
		 System.out.println("salary:"+salary);
		 System.out.println("bonus:" + bonus);
	 }
	 
	public static void main(String[] args) {
//object
		Employeebonus e1 =new Employeebonus();
		e1.employename ="rakhii";
		e1.employeid =18;
		e1.salary = 5000;
		
		e1.calculatebonus();
		e1.displaydetails();
		
		Employeebonus e2 =new Employeebonus();
		e2.employename ="papa";
		e2.employeid =04;
		e2.salary = 4000;
		e2.calculatebonus();
		e2.displaydetails();
		

		
	}

}
