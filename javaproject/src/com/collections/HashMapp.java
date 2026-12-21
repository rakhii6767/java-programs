package com.collections;

import java.util.HashMap;

public class HashMapp {

	public static void main(String[] args) {
		HashMap<Integer , String>h1 = new HashMap<>();
		h1.put(1, "rakhii");
		h1.put(2, "papa");
		h1.put(4, "rahul");
		h1.put(3, "rajitha");
		h1.put(5, "vinodh");
		System.out.println(h1);
		
		System.out.println(h1.get(3));
		System.out.println(h1.remove(5));
		System.out.println(h1);
		System.out.println(h1.keySet());
		System.out.println(h1.values());
		 
		

		
		
		

	}

}
