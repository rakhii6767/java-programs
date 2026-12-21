package com.collections;

import java.util.NavigableSet;
import java.util.TreeSet;

public class Navigblesett {

	public static void main(String[] args) {
		NavigableSet<Integer>n1 = new TreeSet<>();
		n1.add(10);
		n1.add(30);
		n1.add(70);
		n1.add(180);
		n1.add(100);
		System.out.println(n1);
		System.out.println(n1.lower(70));
		System.out.println(n1.higher(30));
		System.out.println(n1.floor(70));
		System.out.println(n1.ceiling(100));
		System.out.println(n1.descendingSet()); 
		

	}

}
