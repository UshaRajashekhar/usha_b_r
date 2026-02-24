package com.usha.javaeightfeatures;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class DistinctMethod {

	public static void main(String[] args) {
		Integer a[]= {10,20,50,30,20,10};
		List<Integer>  list = Arrays.asList(a).stream().distinct().collect(Collectors.toList());
		System.out.println(list.toString());
		List<Integer> list1 = Arrays.asList(a);
		List<Integer>  list2 = list1.stream().distinct().collect(Collectors.toList());
		System.out.println(list2);
		
		String str[]= {"a",null," "," ","b","a","ab","ab"};
		List<String> strlist= Arrays.asList(str).stream().distinct().collect(Collectors.toList());
		System.out.println(strlist);
		
		
		
	}
}
