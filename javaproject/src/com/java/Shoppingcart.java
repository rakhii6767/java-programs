package com.java;

public class Shoppingcart {
	
	String customername;
	String productname;
	double price;
	int quantity;
	 double finalamount;
	
	static String storename ="mobilestore";  
	
	void addproduct( String pname,double pr,int qty) {
		productname = pname;
		price =pr;
		quantity =qty;
		System.out.println("product added sucessfully");
		
	}
	void calculatetotal(double discount) {
		 double totalprice= price *quantity;
		double  discountprice = totalprice *discount/100;
		finalamount = totalprice -discountprice;
		
	}
	void displaycart() {
		System.out.println("storename:" + storename);
		System.out.println("customername:" + customername);
		System.out.println("productname:" + productname);
		System.out.println("price:" + price);
		System.out.println("quantity:" + quantity);
		System.out.println("finalamount:" + finalamount);
		
	}
	

	public static void main(String[] args) {
		
		Shoppingcart s1 =new Shoppingcart();
		s1.customername ="rakhii";
		s1.addproduct("mobile",23000,2);
		s1.calculatetotal(10);
		s1.displaycart();
		
		Shoppingcart s2 =new Shoppingcart();
		s2.customername ="papa";
		s2.addproduct("laptop",500000,4);
		s2.calculatetotal(10);
		s2.displaycart();
	}

}
