package com.usha.javaeightfeatures;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

class StudentDeatils {
	String name;
	String address;
	int regno;

	public StudentDeatils(String name, String address, int regno) {
		super();
		this.name = name;
		this.address = address;
		this.regno = regno;
	}

	public String getName() {
		return name;
	}

	public String getAddress() {
		return address;
	}

	public int getRegno() {
		return regno;
	}

}

public class FlatMapEx1 {

	public static void main(String[] args) {
		List<StudentDeatils> list = new ArrayList<>();
		list.add(new StudentDeatils("isha", "pune", 111));
		list.add(new StudentDeatils("vishu", "chennai", 222));
		list.add(new StudentDeatils("anju", "banglore", 444));
		list.add(new StudentDeatils("vaishnavi", "mysore", 333));

		List<List<StudentDeatils>> nestedlist = new ArrayList<>();
		nestedlist.add(list);
		List<StudentDeatils> slist = nestedlist.stream().flatMap(List::stream).collect(Collectors.toList());
		slist.forEach(n -> {
			System.out.println(n.getName() + "::" + n.getAddress() + "::" + n.getRegno());
		});
		List<String> details = nestedlist.stream().flatMap(List::stream).map(d -> d.getName().toUpperCase()).collect(Collectors.toList());
		System.out.println(details);
		List<StudentDeatils> pdetails = nestedlist.stream().flatMap(List::stream).filter(f->f.getAddress().equals("pune")).collect(Collectors.toList());
		pdetails.forEach(n -> {
			System.out.println(n.getName() + "::" + n.getAddress() + "::" + n.getRegno());
		});
	}

}
