package com.java;

public class Studentss {
	//instance
	String studentnames;
	int rollnumber;
	int marks;
	char grade;
	//static
	 static int totalstudents  =50;
	 // method calculation
	 void calculategrade() {
		 if (marks >=90) {
			 grade = 'A';
		 }
		 else if (marks>=80) {
			 grade ='B';
		 }
		 else if (marks>=70) {
			 grade ='D';
		 }
		 else  {
			 grade ='D';
		 }
	 }
		 //method lo displaydetails
		 void displaydetails() {
			System.out.println(" studentnames:" +  studentnames); 
			System.out.println(" rollnumber:" +  rollnumber);
			System.out.println("marks:" + marks);
			System.out.println("grade:" + grade);
		 }
	 
	public static void main(String[] args) {
	 //object create and call
		Studentss s1 = new Studentss();
		s1.studentnames ="rakhii";
		s1.rollnumber = 18;
		s1.marks =93;
		 s1.calculategrade();
		 s1.displaydetails();
		 
		 Studentss s2 = new Studentss();
		 s2.studentnames ="papa";
			s2.rollnumber = 04;
			s2.marks =87;
			 s2.calculategrade();
			 s2.displaydetails();
		 
		
		
	}

}
