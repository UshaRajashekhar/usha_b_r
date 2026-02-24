package com.usha.java8practice;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class GroupingByFuntionalIdentiyEx {

	public static void main(String[] args) {
		
		String str="usha is doing happy pongal";
		
		Map<Character, Long>  occursCharaterOfCount= str.chars()
		  .mapToObj(c->(char)c)
		  .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		  //(Collectors.groupingBy(c->c, Collectors.counting()));
		
		System.out.println(occursCharaterOfCount);
		
		String result=occursCharaterOfCount.entrySet().stream()
		.map(entry-> entry.getKey()+"-"+entry.getValue())
		.collect(Collectors.joining(","));
		
		System.out.println(result);
		
	}

}
