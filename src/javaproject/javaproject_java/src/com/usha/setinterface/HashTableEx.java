package com.usha.setinterface;

import java.util.Hashtable;
import java.util.Map;
import java.util.Set;

public class HashTableEx {

	public static void main(String[] args) {

			Hashtable ht=new Hashtable();
			
			ht.put("null","null");
			ht.put(null, 1);
			
			ht.put(1, 3);
			ht.put(10, 20);
			ht.put(1, null);
			
			ht.put(1, 3);//duplicates are not allowed
			//ht.put("null", null);//Hashtable can not store null keys and null values
			ht.put("java", "sql");
			System.out.println(ht);
			Set<Map.Entry>set=ht.entrySet();
			for(Map.Entry<Object,Object>entry:set) {
				System.out.println(entry.getKey() +"::"+entry.getValue());
			}
				}

}
