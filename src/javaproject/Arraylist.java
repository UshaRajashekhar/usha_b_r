package javaproject;

import java.util.ArrayList;

public class Arraylist {

	public static void main(String[] args) {

		ArrayList al=new  ArrayList();
		al.add("usha");
		al.add("priya");
		al.add(10);
		al.add(null);
		System.out.println(al);
		al.remove(0);
		for(Object obj : al) {
			System.out.println(obj);
			
		}
		for(int i=0;i<=al.size();i++) {
			System.out.println(al.get(i));
		}

		
	}

}
