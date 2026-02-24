package com.usha.javaeightfeatures;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class PredicateFunction {

	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(10, 50, 20, 15, 5, 8);
		Predicate<Integer> greater = number -> number <= 20;
		System.out.println(greater.test(19));
		list.stream().filter(number -> number <= 20).forEach(System.out::println);
		System.out.println("===================");
		Predicate<Integer> division = n -> n % 2 == 0;
		
		System.out.println(division.test(10) + " is divisible by 2");
		System.out.println(division.test(15) + " is not  divisible by 2");

		System.out.println();
	}
}
