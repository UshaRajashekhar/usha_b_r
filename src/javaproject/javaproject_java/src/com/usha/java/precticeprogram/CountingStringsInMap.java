package com.usha.java.precticeprogram;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
public class CountingStringsInMap {

	public static void main(String[] args) {
		int a[]= {10,20,10,30,10,20};
		HashMap<Integer,Integer> map=new HashMap<>();
		for(Integer i:a) {
			if(map.containsKey(i)) {
				map.put(i, map.get(i)+1);
			}else {
				map.put(i, 1);
			}
		}
		System.out.println(map);
		Set<Map.Entry<Integer,Integer>> set=map.entrySet();
		for(Map.Entry<Integer,Integer> entry:set) {
			System.out.println(entry.getKey() +"="+ entry.getValue());
		}
		
		String s="java is a programming language";
		char ch[]=s.toCharArray();
		HashMap<Character,Integer> hm =new HashMap<>();
		for(Character c:ch) {
			if(hm.containsKey(c)) {
				hm.put(c, hm.get(c)+1);
			}else {
				hm.put(c, 1);
			}
		}
		System.out.println(hm);
	}

}
