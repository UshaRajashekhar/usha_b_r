package com.usha.java8practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RetainAll {
	public static void main(String[] args) {
		List<String> slist=Arrays.asList("usha","priya","usha");
		List<String> name=Arrays.asList("priya","shyamala","raj");
		List<String> result=new ArrayList<>(slist);
		result.retainAll(name);
		System.out.println(result);
	}

}
