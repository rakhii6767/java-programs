package com.java;

 import java.util.ArrayList;
import java.util.Collection;

public class Collecions {

	public static void main(String[] args) {
		Collection<String> c1 =new ArrayList<>();
		c1.add("abhisheksharma");
		c1.add("classen");
		c1.add("ishankishan");
		c1.add("nkr");
		c1.add("head");
		c1.add("patcummins");
		System.out.println(c1);
		
		
		Collection<String> c2 =new ArrayList<>();
		c2.add("dhoni");
		c2.add("rohithsharma");
		c2.add("virat");
		c2.add("hardikpandya");
		c2.add("bhumra");
		c2.add("jadeja");
		System.out.println(c2);
		
		c1.addAll(c2);
		System.out.println(c1);
		

		
		

	}

}
