package com.spring.core;

public class ClassFruite {
	private int cost;
	private String name;
	
	public ClassFruite(int cost,String name) {
		this.cost=cost;
		this.name=name;
	}

	public void getFruite() {
		System.out.println(cost+"::"+name);
	}
}
