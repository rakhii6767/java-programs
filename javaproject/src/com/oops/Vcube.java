package com.oops;

class Device {
	private String brand;
	private int price;

	public void SetBrand(String brand) {
		this.brand = brand;
	}

	String GetBrand(String string) {
		return brand;

	}

	public void SetPrice(int price) {
		this.price = price;
	}

	int GetPrice(int i) {
		return price;

	}
	void dislaydetails() {
		System.out.println("Brand is:" +brand);
		System.out.println("priceis : " + price);
	}}
	 class laptop extends Device{
		 String ram;
		 String processor;
		 void CunIDE() {
			 System.out.println("ram is:"	+ ram);
			 	
			 System.out.println(  "processor:"+processor);
		 }
		 void compilecode() {
			 System.out.println(   "ram is :"+ ram);
			 System.out.println(processor);
		 }
	 }
		 class mobile extends Device {
			 String camera;
			 String battery;
			 
			 void makecall() {
				 System.out.println(" cam:" + camera);
				 System.out.println( " battry is :" +battery);
			 }
			 void takephoto() {
				 System.out.println(" cam is :" + camera);
				 System.out.println(battery);
				 
			 }
		 }	 
	 


public class Vcube {

	public static void main(String[] args) {
		
		 laptop  l1 = new  laptop ();
		 
		 l1.processor ="intelcore";
		 l1.ram ="67";
		l1.SetBrand("dell");
		l1.SetPrice(1000);
		 l1.CunIDE();
		 l1.compilecode();
		 l1.dislaydetails();
		 
		 
		 
		 mobile m1 = new  mobile();
		 m1.SetBrand("SAMSUNG");
		 m1.SetPrice(676767);
		  m1.camera = "64";
		  m1.battery ="8gb";
		  m1.makecall();
		  m1.takephoto();
		  m1.dislaydetails();
		 
		 
		 
		 
		
		

		
		

	}

}
