package com.usha.java8practice;

import java.util.Arrays;
import java.util.List;
import java.util.function.BiPredicate;
import java.util.function.Predicate;

public class PredicateAndBipredicate {

	public static void main(String[] args) {

		Predicate<Integer> p = pred -> pred > 50;
		{
			boolean result = p.test(60);// true
			System.out.println(result);
		}
		;
		Predicate<String> str = s -> s.contains("java");
		{
			System.out.println(str.test("java Program"));// true
		}
		;
		BiPredicate<Integer, Integer> bp = (a, b) -> (a == b);
		System.out.println(bp.test(50, 100));// false
		System.out.println("===========");
		Integer[] arr = { 10, 20, 50, 80 };
		List<Integer> list = Arrays.asList(arr);
		list.stream().filter(p).forEach(System.out::println);
		list.stream().filter(num -> (num == 50)).forEach(System.out::println);
	}

}
