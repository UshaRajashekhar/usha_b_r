package com.java.spring.singletonpattern;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class ImmutableClass {
	private final int num;
	private final String name;
	private Map<String,Integer>map;
	
	public  ImmutableClass(int num,String name,Map<String,Integer>map) {
		this.num=num;
		this.name=name;
		this.map=new HashMap(map);
	}

	public int getNum() {
		return num;
	}

	public String getName() {
		return name;
	}

	public Map<String, Integer> getMap() {
		Map<String,Integer> hm= new HashMap<>(map);
		return Collections.unmodifiableMap(hm);
		//return Collections.unmodifiableMap(new HashMap<>(map));
	}
	
	
	

}
