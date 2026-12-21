package com.java;

public class Loanmanagement {
	String customername;
	double loanamount;
	int intrestrate;
	int loantenure;
	private double intrest;
	
	double calculateintrest(double loanamount,int intrestrate ) {
		double intrest=(loanamount*loantenure*intrestrate)/100;
		return intrest;		
	}
	double calculatetotalamount(double intrest) {
		double totalamount = intrest +loanamount;
		return totalamount;
		
	}
	double calculatemonthlyemi( double totalamount,int loantenure) {

		double monthlyemi = totalamount/ (loantenure*12);
		return monthlyemi;
	}
	void displayloansummary( double intrest,double totalamount,double emi) {
		System.out.println("customername:" + customername);
		System.out.println("loanamount:" + loanamount);
		System.out.println("intrestrate" + intrestrate);
		System.out.println("loantenure:" + loantenure);
		
	
	}

	public static void main(String[] args) {
		Loanmanagement sc =new Loanmanagement();
		sc.customername = "rakhii";
		sc.loanamount =500000;
		sc.intrestrate =8;
		sc. loantenure =5;
		double calculateintrest =sc.calculateintrest(sc.loanamount,sc.intrestrate );
		double calculatetotalamount = sc.calculatetotalamount(sc.intrest);
		double calculatemonthlyemi =sc.calculatemonthlyemi(sc.calculatetotalamount(0),sc. loantenure) ;
		
		System.out.println("calculateintrest:" +calculateintrest);
		System.out.println("calculatetotalamount:" +calculatetotalamount);
		System.out.println("calculatemonthlyemi:" + calculatemonthlyemi);
		
		

	}

}
