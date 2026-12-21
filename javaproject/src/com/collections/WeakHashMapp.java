package com.collections;

import java.util.WeakHashMap;

public class WeakHashMapp {

	public static void main(String[] args) {
		WeakHashMap <String , Integer>w1 = new WeakHashMap<>();
		
		String s1 = new String ("java");
		
		w1.put(" Key", 100);
		System.out.println(w1);
		s1=null;
		System.gc();
		System.out.println(w1);
		
		

	}

}
