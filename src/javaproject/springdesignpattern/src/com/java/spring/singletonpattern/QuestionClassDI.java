package com.java.spring.singletonpattern;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;

public class QuestionClassDI {
	private int id;
	private String name;
	private List<String> list;
	private Properties properties;
	public QuestionClassDI( int id,String name,List<String> list,Properties properties) {
		this.id=id;
		this.name=name;
		this.list=list;
		this.properties=properties;
	}
	public void getDetails() {
		System.out.println("ID :: "+id+" Name :: "+name);
		Iterator<String> itr=list.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		
		Enumeration<Object> en=properties.elements();
		while(en.hasMoreElements()){
			System.out.println(en.nextElement());
		}
		
	}
	
	
}
