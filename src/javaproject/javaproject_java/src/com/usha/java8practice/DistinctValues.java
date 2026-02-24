package com.usha.java8practice;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public class DistinctValues {
	public static void main(String[] args) {
		System.out.println("removed duplicates in the array");
		int nums[]= {2,3,2,4,3,5,1,2};
		Arrays.stream(nums).distinct().sorted().forEach(System.out::println);
		
		System.out.println(" unique element in the array ");
			Map<Integer,Long>result=Arrays.stream(nums).boxed().collect(Collectors.groupingBy(n->n,Collectors.counting()));
			result.entrySet().stream().filter(e->e.getValue()==1).forEach(e->
			System.out.println(e.getKey()));

	
			}

}
