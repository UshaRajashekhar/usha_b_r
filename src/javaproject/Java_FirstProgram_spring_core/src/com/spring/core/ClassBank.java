package com.spring.core;

import org.springframework.beans.factory.annotation.Autowired;

public class ClassBank {
	@Autowired(required = false) //use @Autowired for objects
	int accnum;
	int phnum;
	String name;

	public int getAccnum() {
		return accnum;
	}


	public int getPhnum() {
		return phnum;
	}

	public void setPhnum(int phnum) {
		this.phnum = phnum;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return "ClassBank [accnum=" + accnum + ", phnum=" + phnum + ", name=" + name + "]";
	}

}
