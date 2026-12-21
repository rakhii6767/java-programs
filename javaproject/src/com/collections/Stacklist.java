package com.collections;
import java.util.Stack;


public class Stacklist {

	public static void main(String[] args) {
		Stack<String> s1 = new Stack <>();
		s1.push("rakhii");
		s1.push("apapai");
		s1.push("papa");
		s1.push("rakhii");
		s1.push("cutie");
		System.out.println(s1);
		System.out.println(s1.peek());
		System.out.println(s1.empty());
		System.out.println(s1.pop());
		System.out.println(s1);
		System.out.println(s1.search("rakhii"));
		
		
	

	}

}
