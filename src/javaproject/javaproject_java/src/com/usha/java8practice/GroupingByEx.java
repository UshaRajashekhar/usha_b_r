package com.usha.java8practice;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupingByEx {
public static void main(String[] args) {
	
	List<Integer> list=Arrays.asList(1,2,5,6,8);
	Map<String,List<Integer>> oddeven=list.stream().collect(Collectors.groupingBy(l->(l%2)==0?"even":"odd"));
	System.out.println(oddeven );
	
	
	String str="abbccc";
	char ch[]=str.toCharArray();
	Map<Character,Long> map=str.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(c->c,Collectors.counting()));
	System.out.println(map);
	
	String s= "java jame java java sql sql ";
	String c[]=s.split(" ");
	Map<String,Long> result=Arrays.stream(c).collect(Collectors.groupingBy(e->e,Collectors.counting()));
	System.out.println(result);
	
	
}
}
