package com.usha.javaeightfeatures;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ComparableInJavaEight implements Comparable<ComparableInJavaEight>{
	int age;
	String name;
	public ComparableInJavaEight(int age,String name){
		this.age=age;
		this.name=name;
	}
	
	@Override
	public int compareTo(ComparableInJavaEight o) {
		return this.age-o.age;
		
	}
	
public static void main(String[] args) {
	
	List<ComparableInJavaEight>list=new ArrayList<>();
	list.add(new ComparableInJavaEight(22,"usha"));
	list.add(new ComparableInJavaEight(20,"akanksha"));
	list.add(new ComparableInJavaEight(45,"shyamala"));
	list.add(new ComparableInJavaEight(18,"priya"));
	list.add(new ComparableInJavaEight(52,"rajashekhar"));
	
	Collections.sort(list);
	list.forEach(o-> System.out.println(o.age+"-"+o.name));
			
		}
	
}


