package com.java;

public class Employeee {
	int empid;
	String empname;
	String deptname;
	int sal;
	String designation;
	String status;
	//constructor
	
	
	int getempid() {
		return empid;
	}
	String  getempname() {
		return empname;
	}
	String getdeptname() {
		return deptname;
	}
	int getsalary() {
		return sal;
	}
	void updatesal (int sal) {
		this.sal =sal;
		
	}
	void pramoteemployeee(String newdesignation) {
		designation =newdesignation;
	}
	void updatestatus(String newstatus) {
		status = newstatus;
	}
	void displayEmployeeedetails() {
		System.out.println("empid:" + getempid());
		System.out.println("empname:" + getempname());
		System.out.println("deptname:" + getdeptname());
		System.out.println("sal:" + getsalary());
		System.out.println("designation:" +designation);
		System.out.println("status:" + status);
		
	}
	
	
	public static void main(String[] args) {
		Employeee e1 = new Employeee();
		e1.empid = 101;
		e1.empname = "rakhii";
		e1.deptname ="xyz";
		e1.sal = 3533;
		e1.designation = "sofware";
		e1.status = "active";
		e1.displayEmployeeedetails();
	
		e1.pramoteemployeee("abc");
		e1.updatestatus("no");
		e1.displayEmployeeedetails();
		
		
		

	}

}
