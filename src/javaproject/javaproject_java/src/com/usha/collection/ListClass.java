package com.usha.collection;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;

public class ListClass {
	public static void main(String[] args) {
		System.out.println("List without object type");
		List  list=new ArrayList();
		list.add("usha");
		list.add("usha");
		list.add(10);
		list.add(null);
		System.out.println(list);
		System.out.println("List with  object ");

		List<Object> olist=new ArrayList<>();
		olist.add(10);
		olist.add("usha");
		olist.add("usha");
		olist.add(10);
		System.out.println(olist);
		System.out.println("Iterating list using for each loop");

		List<Integer> ilist=new ArrayList<>();
		//ilist.add("usha");//cte ..integer only
		ilist.add(20);
		
		for(Object o:olist) {
			System.out.println(o);
		}
		System.out.println("Iterating list using Iterator");
		Iterator<Object> itr= olist. iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());

		}
		System.out.println("====LinkedList====");
		List<String> linkedlist= new LinkedList<>();
		linkedlist.add("java");
		linkedlist.add("python");
		linkedlist.add("spring");
		linkedlist.add("jdbc");
		
		linkedlist.add(2, "sql");
		linkedlist.addFirst("html");
		for(String s:linkedlist) {
			System.out.println(s);
		}
		System.out.println("vector Class using enumeration for fetching values");
		Vector<Integer> v=new Vector<>();
		v.add(10);
		v.add(120);
		v.add(50);
		v.add(80);
		Enumeration<Integer> e= v.elements();
		while(e.hasMoreElements()) {
			System.out.println(e.nextElement());
		}

		
	}

}
