package com.java;

public class Digitalwatch {
	//instance (no static in question)
	String brandname;
	String watchtype;
	int hours;
	int minutes;
	int seconds;
	int price;
	//instance methods
	void displaytime() {
		System.out.println("time :" +hours + ":" +minutes + " :"+ seconds);
	}
	void displaywatchdetails() {
		System.out.println(" brandname: " +  brandname);
		System.out.println("  watchtype:" +  watchtype);
		System.out.println(" price:" +  price);
	}
	void updatehour() {
		hours =hours+1;
System.out.println(" afer 1 hour:" +hours);
	}
	void updateminutes() {
		minutes = minutes+5;
		System.out.println("after 5 minutes:" + minutes);
	}
	
	public static void main(String[] args) {
	//objectcreation
		Digitalwatch d = new Digitalwatch();
		d.brandname = "casio";
		d.watchtype ="quartz";
		d.hours =10;
		d.minutes =20;
		d.seconds= 30;
		d.price =2500;
		System.out.println("watchdetails:" );
        d. displaywatchdetails();
        System.out.println("updatehour:");
        d.updatehour();
        System.out.println("update minutes:");
        
        d.updateminutes();
 
	}

}
