package com.usha.java8practice;

import java.util.Map;
import java.util.stream.Collectors;

public class GroupByandJoining {
	public static void main(String[] args) {
		String s= "java is a programming language";
		Map<Character,Long>result=s.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(c->c,Collectors.counting()));
		System.out.println(result);
	}

}
