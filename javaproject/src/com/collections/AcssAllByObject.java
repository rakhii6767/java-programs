package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class AcssAllByObject {

	public static void main(String[] args) {

		Collection<Object> c1 = new ArrayList<Object>();

		c1.add("rakhii");
		c1.add("papa");
		c1.add("rahull");
		c1.add(123);
		c1.add(456);
		c1.add(456.5f);
		c1.add(34.5);
		System.out.println(c1);

	}

}
