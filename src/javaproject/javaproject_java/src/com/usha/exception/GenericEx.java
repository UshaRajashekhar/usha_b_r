package com.usha.exception;

import java.util.ArrayList;
import java.util.List;

public class GenericEx {
	public static <T> void display(List<T> list) {
	}

	public static void main(String[] args) {
		List<String> list = new ArrayList<>();
		List<Integer> listint = new ArrayList<>();
		list.add("java");
		list.add("sql");
		list.add("dbms");
		list.add("spring");
		System.out.println("string values" + list);

		listint.add(10);
		listint.add(200);
		listint.add(15);
		listint.add(55);
		System.out.println("Integer values" + listint);

		System.out.println("=======================");
		show(10 + 20);
		show("usha");
		
		String str = "ushaaaaa";
		char ch[] = str.toCharArray();

		int count = 0;

		for(char c : ch) {
		    System.out.print(c);
		    count++;
		    if(count < ch.length) {
		        System.out.print(",");
		    }
		}
		
		System.out.println();
		
		System.out.println("same given string, different logic using for loop and charArray");
		String str1 = "ushaaaaa";
		char ch1[] = str.toCharArray();

		for(int i = 0; i < ch1.length; i++) {
		    System.out.print(ch1[i]);
		    if(i < ch1.length - 1) {  // avoid last comma
		        System.out.print(",");
		    }
		}


	}

	public static <T> void show(T value) {
		if(value instanceof Integer)
		System.out.println("sum ::" + value);
		
		if(value instanceof String)
		System.out.println("name is  ::" + value);
		
		
	}

}
