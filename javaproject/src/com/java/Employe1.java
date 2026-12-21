package com.java;

public class Employe1 {
	 String employename;
	 double salary;
	 boolean doorpower;
	 boolean blocked;
	 
	 Employe1(String employename,double salary,boolean doorpower, boolean blocked ){
		 this.employename = employename;
		 this.salary = salary;
		 this.doorpower = doorpower;
		 this.blocked = blocked;	 
	 }
	 void checkaccess() {
		 boolean access =doorpower && ! blocked;
		 System.out.println("employeename:" + employename );
		 System.out.println("salary:" + salary);
		 System.out.println("doorpower satus:" + doorpower);
		 System.out.println("blockedstatus:" +blocked );
		 System.out.println("acessstatus:" +access );
		 
	 }
	 
	public static void main(String[] args) {
		Employe1 e1 = new Employe1("rakhii",5000,true,false);
		e1. checkaccess();
	

	}

}
