package com.oops;
class person{
	String name;
	int age;
	void display() {
		System.out.println("name :" + name);
		System.out.println("age :" +  age);
	}
}
class Student extends person{
	void enrollinclasess() {
		System.out.println(  " java is simople by "+ name  );
	}
	
}
class Teacher extends person{
	void assigngrades() {
		System.out.println(   " classs are held under"   +name    );
	}
}
class Staff extends person{
	void completetask() {
		System.out.println("ALL works are performed by " +  name   );
	}
	
}

public class SchoolManagementSystem {
 
	public static void main(String[] args) {
		Student  s1 = new Student ();
		s1.name ="jeevan";
		s1.age = 24;
		s1.display();
		s1.enrollinclasess();
	Teacher t1 = new Teacher();
		t1.name="rakhii";
		t1.age = 21;
		t1.display();
		t1. assigngrades();
		 Staff s2 = new  Staff();
		 s2.age =21;
		 s2.name ="Rakhii";
		 s2.completetask();
		 s2.display();
	
	}

}
