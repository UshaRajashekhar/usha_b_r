package com.usha.javaeightfeatures;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class PredicateFunctionInterface {

	public static void main(String[] args) {
		String str[]= {"ushi","priya","shyamala","rajashekhar"};
		List<String> list=Arrays.asList(str);
		Predicate<String > p=letter->letter.startsWith("u");
		
		Predicate<String > p1=letter->letter.endsWith("a");
		Predicate<String > combine=p.and(p1);

		list.stream().filter(p).forEach(System.out::println);
		list.stream().filter(combine).forEach(System.out::println);

		
	}

}
