package Jvafeatures;

interface lmda {

	void sum(int a, int b);
};

public class Lmdaxprsn2 {

	public static void main(String[] args) {
		System.out.println(" main mehod sated");
		
		lmda l1 = ( int a, int  b) ->{
			int sum = a+ b;
			System.out.println("sum is "+ sum);
				
		};
		l1.sum(10, 34);
		
		
		

	}

}
