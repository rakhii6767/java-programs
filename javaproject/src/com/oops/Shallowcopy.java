package com.oops;

class student implements Cloneable{
	int id;
	String name;
	String adress; 
	  
	@Override
	protected Object clone () throws CloneNotSupportedException {
		return super.clone();
		
		
	}
	public student( int id,String name,String adress) {
		this.id =id;
		this.name = name;
		this.adress=adress;
	}
}

class adress{
	String city; 
	
	public adress (String city) {
		this.city =city;
	}
}
public class Shallowcopy {

	public static void main(String[] args) throws CloneNotSupportedException {
		 adress a1 =new  adress( "warangal");
		 student s1 = new student(1,"rakhii","hyderabd");
		 
		 System.out.println(s1.id);
		 System.out.println(s1.name);
		 System.out.println(s1.adress);
		 
		 student s2 = ( student) s1.clone();
		 System.out.println(s2.id);
		 System.out.println(s2.name);
		 System.out.println(s2.adress);
	}

}
