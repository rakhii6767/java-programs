package com.collections;
import java.util.ArrayList;
import java.util.Iterator;

public class Itterator {

	public static void main(String[] args) {
		ArrayList <Integer> a1 = new ArrayList <>();
		
		a1.add(10);
		a1.add(20);
		a1.add(30);
		a1.add(40);
		a1.add(50);
	
		Iterator<Integer> i1 = a1. iterator();
		while(i1.hasNext()) {
			System.out.println(i1.next());
		}

	}

}
