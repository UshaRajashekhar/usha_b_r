package com.usha.java8practice;

import java.util.Arrays;

public class ArrayCustomClass {
	int id;
	String name;
	public ArrayCustomClass(int id, String name) {
		this.id = id;
		this.name = name;
	}
	public int  getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	@Override
	public String toString() {
		return "ArrayCustomClass [id=" + id + ", name=" + name + "]";
	}
	public static void main(String[] args) {
		ArrayCustomClass arr[] = new ArrayCustomClass[2];
			arr[0]= new ArrayCustomClass(11,"ane");
			arr[1]= new ArrayCustomClass(12,"two");
		
		Arrays.stream(arr).forEach(System.out::println);
		
	}

}
