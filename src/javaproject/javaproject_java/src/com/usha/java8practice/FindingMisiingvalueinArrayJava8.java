package com.usha.java8practice;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class FindingMisiingvalueinArrayJava8 {
	public static void main(String[] args) {
		int[] arr = {1,1,6,4, 6};

		int min = IntStream.of(arr).min().getAsInt();
		int max = IntStream.of(arr).max().getAsInt();

		Set<Integer> set = IntStream.of(arr)
		                            .boxed()
		                            .collect(Collectors.toSet());

		//IntStream.range(IntStream.of(arr).min().getAsInt(), IntStream.of(arr).max().getAsInt())
		IntStream.rangeClosed(min, max)
		         .filter(i -> !set.contains(i))
		         .forEach(System.out::println);

	}

}
