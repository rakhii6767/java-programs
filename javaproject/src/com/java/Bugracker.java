package com.java;

public class Bugracker {
	int bugid;
	String applicationname;
	String bugtitle;
	String severity;
	String priority;
	String status;
	String assigndeveloper;

	Bugracker(int bugid, String applicationname, String bugtitle, String severity, String priority, String status,
			String assigndeveloper) {
		this.bugid = bugid;
		this.applicationname = applicationname;
		this.bugtitle = bugtitle;
		this.severity = severity;
		this.priority = priority;
		this.status = status;
		this.assigndeveloper = assigndeveloper;

	}

	int getbugid() {
		return bugid;
	}

	String bugtitle() {
		return bugtitle;
	}

	String getapplicationname() {
		return applicationname;
	}

	String getbugtitle() {
		return bugtitle;
	}

	String severity() {
		return severity;
	}

	String getpriority() {
		return priority;
	}

	String getstatus() {
		return status;
	}

	String getassigneddeveloper() {
		return assigndeveloper;

	}

	void assigntodeveloper(int bugid, String developername) {
		this.bugid = bugid;

	}
	void updatestatus(String rakesh){
		status=rakesh;
		
	}

	public static void main(String[] args) {

		Bugracker b1 = new Bugracker(101, "java", "error", "medium", "high", "sucess", "rakhii");
		System.out.println("bug id =" + b1.getstatus());
		b1.updatestatus("fAil");
		System.out.println("status:"+b1.status);
		System.out.println("bugtitle:" +b1.bugtitle );
		System.out.println("severity:" +b1. severity);
		System.out.println("priority:"+  b1.priority);
		System.out.println("assigndeveloper:" + b1 . assigndeveloper);
		System.out.println("main mehod ended");
		

		
	}

}
