package com.java;

public class Constructor {
	String employeename;
	double salary;
	String companyname;
	
	Constructor( String employeename ,double salary, String companyname  ){
		this.employeename = employeename;
		this.salary = salary;
		this.companyname =companyname; 
	}
	void display () {
		System.out.println("employeename:" + employeename);
		System.out.println("salary:" + salary);
		System.out.println("companyname:" + companyname);
	}

	public static void main(String[] args) {
		Constructor c1 = new Constructor ( "rakhii",50000,"tcs");
				c1.display();
		
	

	}

}
