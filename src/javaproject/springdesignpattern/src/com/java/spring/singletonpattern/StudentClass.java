package com.java.spring.singletonpattern;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class StudentClass {
	private final  int age;
	private final  String name;
	private final List<String>list;
	
	public StudentClass(int age,String name,List<String>list) {
		this.age=age;
		this.name=name;
		this.list= new ArrayList<>(list);
	}

	public int getAge() {
		return age;
	}

	public String getName() {
		return name;
	}

	public List<String> getList() {
		List<String> list1=new ArrayList<>(list);
		return Collections.unmodifiableList(list1);
	}
	

}
