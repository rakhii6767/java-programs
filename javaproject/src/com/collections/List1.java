package com.collections;

import java.util.List;
import java.util.ArrayList;

public class List1 {

	public static void main(String[] args) {

		List<Integer> l1 = new ArrayList<>();
		l1.add(10);
		l1.add(1,200);
		l1.add(2,300);
		l1.add(400);
		l1.add(3,500);
		l1.add(4,null);
		System.out.println(l1);

	}

}
