package com.usha.javaeightfeatures;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FlatMapMethod {
	public static void main(String[] args) {
		List<String[]> list = Arrays.asList(new String[] { "java", "python" }, new String[] { "c++", "sql" });
		List<String> result = list.stream().flatMap(arr -> Arrays.stream(arr)).collect(Collectors.toList());
		System.out.println(result);
		System.out.println("splitting string words");
		List<String> lstring = Arrays.asList("hello", "world");
		List<String> res = lstring.stream().map(n -> n.split("")).flatMap(Arrays::stream).collect(Collectors.toList());
		System.out.println(res);
	}

}
