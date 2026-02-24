package com.usha.java8interviewQuestions;

import java.util.Arrays;
import java.util.List;

public class Multipleof5 {
	public static void main(String[] args) {
		Integer arr[]= {10,5,2,4,9,15};
		List<Integer> arrlist=Arrays.asList(arr);
		arrlist.stream().filter(i -> i % 5 ==0).forEach(System.out::println);
		System.out.println("using primitive type");
		int arr1[]= {8,4,6,7,9};
		List<int[]>resultList=Arrays.asList(arr1);
		Arrays.stream(arr1).filter(b->b%2==0).forEach(System.out::println);
		
		
		
		
	}

}
