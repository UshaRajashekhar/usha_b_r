package com.usha.core.java.projects.model;

public class Student {
	
	private int sid;
	
	private String name;
	
	private int age;
	
	//private String address;
	
	public Student( int sid, String name, int age) {
		this.sid=sid;
		this.name=name;
		this.age=age;
	
	}

	public int getSid() {
		return sid;
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	@Override
	public String toString() {
		return "Student [sid=" + sid + ", name=" + name + ", age=" + age + "]";
	}
	
	
	
	

}
