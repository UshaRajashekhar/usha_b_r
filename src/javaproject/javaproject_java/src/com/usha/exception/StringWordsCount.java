package com.usha.exception;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class StringWordsCount {

	public static void main(String[] args) {

		String string="i want to get job and next want to learn dance";
		String str[]=string.split("");
		
		HashMap<String,Integer>map=new HashMap<>();
		for(String ss:str) {
			if(map.containsKey(ss)){
				map.put(ss, map.get(ss)+1);
				
			}else {
				map.put(ss, 1);
			}
		}
		System.out.println(map);
		Set<Map.Entry<String, Integer>>obj=map.entrySet();
		for(Map.Entry<String, Integer>entry:obj) {
			if(entry.getValue()>2) {
				System.out.println(entry.getKey()+":"+entry.getValue());
			}
			
		}
	}	
	}


