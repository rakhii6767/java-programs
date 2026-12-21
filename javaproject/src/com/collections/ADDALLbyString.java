package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class ADDALLbyString {

	public static void main(String[] args) {
		Collection<String> c1 = new ArrayList<String>();
		c1.add("Abhishek");
		c1.add("vaibhav");
		c1.add("head");
		c1.add("classen");
System.out.println(c1);

		Collection<String> c2 = new ArrayList<String>();
		c2.add("nkr");
		c2.add("patcmns");
		c2.add("ishan");
		c2.add("tilak");
System.out.println(c2);

Collection<String> c1c2= new ArrayList<String>();
c1c2.addAll(c1);
c1c2.addAll(c2);
System.out.println(c1c2);
	}

}
