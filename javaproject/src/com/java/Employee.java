package com.java;

public class Employee {
	String employeename;
	double monthlysalary;
	double monthlygst;
	double monthlypf;
	double netmonthlysalary;
	double annualgst;
	double annualpf;
	double annualnetsalary;

	
	void calculatemonthlypf() {
		monthlypf= (monthlysalary*2)/100;
	}
	void calculatemonthlygst() {
		monthlygst =(monthlysalary*3)/100;
	}
	void calculatenetmonthlysalary() {
		monthlysalary =(monthlysalary-monthlygst-monthlypf);
	}
	void calculaeannualgst() {
		annualgst=(monthlygst*12);
	}
	void calculateannualpf() {
		annualpf=(monthlypf*12);
	}
	void calculateannualnetsalary() {
		annualnetsalary=(netmonthlysalary*12);
	}
	
	void  employeedetails() {
		System.out.println("monthlysalary:"+monthlysalary);
		System.out.println("monthlypf:" +monthlypf);
		System.out.println("monthlygst:"+monthlygst);
		System.out.println("annualgst:"+annualgst);
		System.out.println("annualpf:"+annualpf);
		System.out.println("annualnetsalary:"+annualnetsalary);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee emp = new Employee();
		emp.employeename = "james";
		emp.monthlysalary =5000;
		
		emp.calculatemonthlypf();
		emp.calculatemonthlygst();
		emp.calculatenetmonthlysalary();
		emp.calculaeannualgst();
		emp.calculateannualpf();
		emp.calculateannualnetsalary();
	    emp.employeedetails();  

	}   

}







