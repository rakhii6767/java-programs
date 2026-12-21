package com.collections;

import java.util.ArrayList;
import java.util.List;

public class subList2 {

	public static void main(String[] args) {
		List<Integer>l1= new ArrayList<>();
		l1.add(0,10);
		l1.add(1,90);
		l1.add(2,20);
		l1.add(3,30);
		l1.add(4,40);
		l1.add(5,150);
		l1.add(6,60);
		l1.add(7,100);
		System.out.println(l1.subList(3, 7));
		

	}

}
