package com.usha.java.precticeprogram;

import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FrequencyUsingBruteForce {
	public static void main(String[] args) {
		String str="Success";
		for(int i=0;i<str.length();i++) {
			int count=0;
			for(int j=0;j<str.length();j++) {
				if(str.toLowerCase().charAt(i)==str.toLowerCase().charAt(j)) {
					count++;
				}
				
			}
			System.out.println(count);
	
		}
		System.out.println("using java 8");
		char ch[]=str.toCharArray();
		Map<Character,Long> frequency= str.toLowerCase().chars().mapToObj(s->(char)s).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		//System.out.println(frequency);
		frequency.forEach((k,v)->{
			System.out.println(k +":"+v);
		});
	}

}
