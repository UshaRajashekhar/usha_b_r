package com.spring.core;

import org.springframework.beans.factory.annotation.Autowired;

public class ClassA {
	int id;
	String name;
	
	//@Autowired
	ClassB classb;
	
	public ClassA(int id,String name,	ClassB classb) {
		this.id=id;
		this.name=name;
		this.classb=classb;
		
	}
	public ClassA() {}
	public void printA() {
		System.out.println("===printA===");
		classb.printB();
		
	}
	public void setId(int id) {
		this.id = id;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setClassb(ClassB classb) {
		this.classb = classb;
	}
	
	
}
