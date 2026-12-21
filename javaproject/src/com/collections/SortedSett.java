package com.collections;

import java.util.SortedSet;
import java.util.TreeSet;

public class SortedSett {

	public static void main(String[] args) {
		
		SortedSet <Integer> s1 = new TreeSet<>();
		s1.add(20);
		s1.add(50);
		s1.add(80);
		s1.add(30);
		s1.add(90);
		s1.add(20);
		System.out.println(s1);
		System.out.println(s1.first());
		System.out.println(s1.last());
		System.out.println(s1.tailSet(30));
		System.out.println(s1.headSet(80));
		
		
		
	

	}

}
