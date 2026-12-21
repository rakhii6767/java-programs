package com.oops;
// private data access  within the class 
// private data we can access by using setters and getters
public class Employeeprivate1 {
	private int eid ;
	private String ename;
	private double sal;
	// FOR 1ST data
	public  void SetEid(int eid) {
		this.eid=eid;
	}
	public int GetEid() {
		return eid;
	}
	
	//for 2nd dATA
	   public void SetEname ( String ename) {
		   this.ename =ename;
	   }
	     public String GetEname() {
	    	 return ename;
	     }
	   
	

}
