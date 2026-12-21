package ConsoleApplication;

import java.util.Scanner;

public class PersonalLoan extends LoanClass {
	
	Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("lets do our application");
		
		PersonalLoan p1 = new PersonalLoan();
		
		double salary = p1.GetEmployeeSalary();
		int cibil = p1.GetCibilScore();
		if( salary>=100000 && (cibil >=300&& cibil < 900)) {
			System.out.println("your LOan is started");
			
			if(p1.isAadharValid() && p1.isPanValid()&& p1.isPhoneValid() ) {
				System.out.println("congratulation loan is aproved ");
			}else  {
				System.out.println("something went wrong");
			}
			
			}else {
				System.out.println("loan is rejected");
			}
		}
	
	
		double GetEmployeeSalary() {
			System.out.println("enter your salary");
			 double salary =sc.nextDouble();
			 return salary;
		}
		
		int GetCibilScore() {
			System.out.println("enter your cibil score");
			  int cibil = sc.nextInt();
			  return cibil;
		}
		double Getroi() {
			double roi =14; 
			int cibil = GetCibilScore();
			
			if(cibil>800 && cibil<=900) {
				System.out.println("EXCELENT cibil score");
				roi=roi-5;
			}else if(cibil>750 && cibil<=800){
				System.out.println("VERY GOOD CIBIL SCORE");
				roi=roi-4;
			}else if(cibil>700 && cibil<=750){
				System.out.println("GOOD CIBIL SCORE");
				roi=roi-3;
			}else if (cibil>600 && cibil<=700){
				System.out.println("AVRAGE CIBIL SCORE");
				roi=roi-2;
			}else if(cibil>=300 && cibil<=600) {
				System.out.println("pOOR CIBIL");
				roi=roi-1;
			}else {
				System.out.println(" INVaLID CIBIL");
			}
			return  roi;
		}
		boolean isAadharValid(){
			System.out.println(" enter your adharrcard number");
			String  aadhar = sc.next();
			boolean aadharstatus =aadhar.matches("[2-9]{1}[1-9]{11}");
			return aadharstatus;
		}
		boolean isPanValid(){
			System.out.println(" enter your pancard number");
			String  pan = sc.next();
			boolean panstatus =pan.matches("[A-Z]{5}[0-9]{4}[A-Z]");
			return panstatus;
		}
		boolean isPhoneValid(){
			System.out.println(" enter your phone number");
			String  phone = sc.next();
			boolean phonestatus =phone.matches("[6-9]{1}[0-9]{9}");
			return phonestatus;
		}
		
}






