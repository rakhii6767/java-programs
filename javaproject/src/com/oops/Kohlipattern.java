package com.oops;

public class Kohlipattern {

	public static void main(String[] args) {
		char ch ='a';
        String s ="ABHISHEK";
        
        for( int i=0;i<8;i++) {
        	for (int j=0; j<8;j++) {
        		
        		if(i==j || i+j==7) {
        			System.out.print(s.charAt(i) + " ");
        			
        		} else {
        			System.out.print(ch +" ");
        			ch++;
        		}
        		
        	}
        	System.out.println();
        }

	}

}
