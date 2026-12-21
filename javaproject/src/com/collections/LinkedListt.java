package com.collections;

import java.util.LinkedList;

public class LinkedListt {
	// nodes

	public static void main(String[] args) {
		LinkedList<Integer> l1 = new LinkedList<>();
		l1.add(10);
		l1.add(20);
		l1.add(30);
		System.out.println(l1);
		l1.add(40);
		System.out.println(l1);
		System.out.println(l1.remove(2));
		System.out.println(l1);
		l1.addFirst(67);
		System.out.println(l1);

	}

}
