package com.java;

public class Typecasting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// DATA TYPES = BYTE  SHHHORT  INT LONG FLOAT DOUBLE ...CHAR BOOLEAN
		// TYPE CASTING = WHICH CONVERTS ONE DTAA TYP INTO ANOTHER DATA TYPE
		
		
		 //1) IMPLICITY = CONVERTS SMALL DATA TYPE INTO LARGE DATA TYEP
		
		   byte a =100;
		   short b =a;
		   System.out.println("byte value:" +a );
		   System.out.println("short value:"+b);// automatically converts
		   
		   
		    // EXPLICITY = CONVERTS LARGE DATA TYPE INTO SMALL DATA TYEPS
		   
		   double x = 200 ;
		   int y = (int)x;//  ssss                       //manual ga rayali 
		   System.out.println("doubl value" + x); 
		   System.out.println("int value" +y);

	}

}
