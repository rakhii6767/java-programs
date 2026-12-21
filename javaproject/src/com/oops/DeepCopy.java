package com.oops;

class Employee{
	int id;
	String name;
	Address1 address1;
	
	public Employee(int id,String name, Address1 address1) {
		this.id=id;
		this.name=name;
		this.address1 =address1;
	}
	Employee(Employee e1) {
	    this.id = e1.id;
	    this.name = e1.name;
	    this.address1 = new Address1(e1.address1);
	}
	}		

  class Address1{
	String city; 
	public Address1(String city) {
		this.city=city;
	}
	Address1(Address1 a1){
		this.city= a1.city;
		
	}
	
	
}

public class DeepCopy {

	public static void main(String[] args) {
		Address1 a1 =new Address1("hyderabad");
		 Employee e1 =new  Employee(1,"rakhii",a1);
		 System.out.println(e1.id);
		System.out.println(e1.name);
		System.out.println(e1.address1.city);
		
		 Employee e2 =new  Employee(1,"rakhii",a1);
		 System.out.println(e2.id);
			System.out.println(e2.name);
			System.out.println(e2.address1.city);
			e2.address1.city="warangal";
			
			
		
		 
	}

}
