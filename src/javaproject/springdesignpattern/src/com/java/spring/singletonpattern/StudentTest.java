package com.java.spring.singletonpattern;

import java.util.ArrayList;
import java.util.List;

public class StudentTest {
	public static void main(String[] args) {
		List<String> lis=new ArrayList<>();
		lis.add("Kannada");
		lis.add("English");
		lis.add("Social");
		StudentClass s= new StudentClass(15, "Ajay", lis);
		System.out.println("Name:: "+s.getName()+" Age:: "+s.getAge()+" Subjects:: "+s.getList());
		
		for(String l:lis) {
			System.out.println(l);
		}
		//lis.add("Hindi");
		//System.out.println(s.getList());
	}

}
