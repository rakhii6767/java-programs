package com.java;

public class Consructor1 {
	String title ;
	String author;
	int price;
	
	Consructor1(String title,String author,int price){
		this.title= title;
		this.price=price;
		this. author= author;
	}

	public static void main(String[] args) {
		Consructor1 c1 = new Consructor1("novel","rakhii",23547);
		System.out.println(c1.author);
		System.out.println(c1.price);
		System.err.println(c1.title);
		
		
		
		
		

		
	}

}
