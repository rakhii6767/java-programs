package com.java;

public class Student {
	Integer studentid;
	String studentname;
	String gender;
	String branchname;
	 static String collegename="knrr";
	 
	void displaydetails() {
		System.out.println("studentid:" + studentid);
		System.out.println("studentname:" + studentname);
		System.out.println("gender:" +  gender);
		System.out.println("branchname:" +branchname);
		System.out.println("collegename:" + collegename);
	}

	public static void main(String[] args) {
		Student s1 = new Student();
		Student s2 = new Student();
		
		s1.studentid =418;
		s1.studentname = "rakhii";
		s1 .branchname = "ece";
		s1.gender = "male";
		s1.displaydetails();
		collegename ="vignan";
		s1.displaydetails();
		s2.studentid =404;
		s2.studentname = "papa";
		s2 .branchname = "ece";
		s2.gender = "female";
		s2.displaydetails();
		collegename ="vignan";
		s2.displaydetails();
		
		

	}

}
