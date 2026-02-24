package com.usha.java8interviewQuestions;

import java.util.List;
import java.util.stream.Collectors;

public class AddAndEvenNumber {
	public static void main(String[] args) {
		List<Integer> list = List.of(2, 8, 4, 5, 9);
		List<Integer> s = list.stream().filter(i -> i % 2 == 0).collect(Collectors.toList());
		System.out.println("even " + s);
		List<Integer> odd = list.stream().filter(i -> i % 2 != 0).collect(Collectors.toList());
		System.out.println("odd " + odd);
		System.out.println("seperating  add and even ");
		Object result =list.stream().collect(Collectors.partitioningBy(t->t%2==0));
		System.out.println(result);
		
		list.stream().filter(a->a%2==0).forEach(System.out::println);
	}

}
