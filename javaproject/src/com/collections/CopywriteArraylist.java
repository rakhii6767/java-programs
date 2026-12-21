package com.collections;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class CopywriteArraylist {

	public static void main(String[] args) {
		
		List <Integer> a1 = new CopyOnWriteArrayList<>();
		a1.add(10);
		a1.add(20);
		a1.add(30);
		for( Integer   a:a1) {
			System.out.println(a);
			a1.add(67);
		}
		
		System.out.println(a1);

	}

}
 