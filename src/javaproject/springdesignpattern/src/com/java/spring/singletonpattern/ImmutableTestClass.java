package com.java.spring.singletonpattern;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class ImmutableTestClass {
	public static void main(String[] args) {
		
		Map<String,Integer> hs=new HashMap<>();
		hs.put("Red", 1);
		hs.put("blue", 2);
		hs.put("black", 3);
		
		ImmutableClass ic=new ImmutableClass(101, "colours", hs);
		System.out.println(ic.getName()+" :: "+ic.getNum()+" :: "+ic.getMap());
		
		Set<Map.Entry<String,Integer>> set=hs.entrySet();//ic.getMap().entrySet();
		for(Map.Entry<String,Integer> entry:set) {
			System.out.println(entry.getKey()+" - "+entry.getValue());
		}
		
		//using java 8
		
		ic.getMap().entrySet().stream().forEach(
				entry->System.out.println(entry.getKey()+"::"+entry.getValue())
				);
hs.put("skills", 10);
		
		ImmutableClass ic1=new ImmutableClass(102,"Raj", hs);
		
		System.out.println(ic1.getName()+" "+ic1.getNum());
		//System.out.println(ic1.getMap().put("extra skill", 1111));
	}

}
