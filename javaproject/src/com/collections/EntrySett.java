package com.collections;

import java.security.KeyStore.Entry;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class EntrySett {

	public static void main(String[] args) {

		HashMap<String, String> h1 = new HashMap<>();

		h1.put("TG", "ttelangana");
		h1.put("AP", "andhrapradesh");
		h1.put("kl", "kerala");
		h1.put("ot", "ooty");
		
		Set<Map.Entry<String,String>>e1 = new h1.entrySet();
		for(Entry e:e1) {
			
		}
		

		
		

	}

}
