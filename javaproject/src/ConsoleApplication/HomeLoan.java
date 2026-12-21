package ConsoleApplication;

public class HomeLoan extends LoanClass {

	public static void main(String[] args) {
		 HomeLoan h1 = new  HomeLoan();
		 if(h1.GetEmployeeSalary() >50000 &&  h1.GetCibilScore()>=600 && h1.GetCibilScore()<=900 ) {
			 System.out.println(" home loan started");
			 
			 if(h1.isAadharValid() && h1.isPanValid()&& h1.isPhoneValid()) {
				 System.out.println(" CONGRATULATION HOME LOAN APPROVD");
			 }else {
				 System.out.println("SOMETHING WENT WRONG");
			 }
		 }else {
			 System.out.println("  REJECTED HOMELOAN");
		 }
		 

	}

}
