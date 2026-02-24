package com.usha.java8interviewQuestions;

import java.util.List;
import java.util.stream.Collectors;

public class RemovingDublicateElementFromTheList {
	public static void main(String[] args) {
		List<String> slist=List.of("java","sql","spring","java","python","sql","java");
		List<String> result=slist.stream().map(s->s).distinct().collect(Collectors.toList());
		System.out.println(result);
	}

}
