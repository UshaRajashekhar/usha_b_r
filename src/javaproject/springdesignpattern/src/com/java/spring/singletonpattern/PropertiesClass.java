package com.java.spring.singletonpattern;

import java.util.Properties;

import org.springframework.beans.factory.annotation.Autowired;

public class PropertiesClass {
	private String name;
	public void setName(String name) {
		this.name = name;
	}
	public void setPro(Properties pro) {
		this.pro = pro;
	}
	private Properties pro;
	public String getName() {
		return name;
	}
	public Properties getPro() {
		return pro;
	}
	@Override
	public String toString() {
		return "PropertiesClass [name=" + name + ", pro=" + pro + "]";
	}
	

}
