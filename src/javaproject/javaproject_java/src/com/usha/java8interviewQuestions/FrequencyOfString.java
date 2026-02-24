package com.usha.java8interviewQuestions;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FrequencyOfString {

	public static void main(String[] args) {
		String s= "java is a programming language";
		char ch[]=s.toCharArray();
		Map<Character, Long>  result=s.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		System.out.println(result);
		result.entrySet().forEach(e->{
			System.out.println(e.getKey()+"->"+e.getValue());
			
		});
		List<String> list=List.of("usha","priya");
		Map<String,Long> resu=list.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		System.out.println(resu);
		

	}

}
