package StringHandling;

public class Concat {

	public static void main(String[] args) {
		String s1 = "rakhi";
		String s2 = " papa";
		 s1=s1.concat(s2);
		System.out.println(s1);
		
		String s3 ="rahul";
		String s4 =" rajitha";
		String s5 = s3 +s4;
		System.out.println(s5);
		System.out.println(s3.concat(s4));
		System.out.println("loveyouuamma" + 143+s4);
		
		
		int a=10;
		int b =20;
		System.out.println("sum:" + 10+20 );
	}

}
