package Jvafeatures;

interface lmd {

	void hello();
}

public class Lamdaxprsn1 {

	public static void main(String[] args) {

		System.out.println("man mehod startd ");
		lmd l1 =()->{ 
			System.out.println("this is lamda xprsson");
			
		};
		
		l1.hello();

		System.out.println("main mthod ended");

	}

}
