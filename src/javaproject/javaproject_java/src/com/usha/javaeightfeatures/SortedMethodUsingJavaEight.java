package com.usha.javaeightfeatures;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortedMethodUsingJavaEight {

	public static void main(String[] args) {
		Integer arr[]= {10,50,20,80,30};
		List<Integer> list=Arrays.stream(arr).sorted().collect(Collectors.toList());
		System.out.println(list);
		
		List<Integer> reverse =Arrays.stream(arr).sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		System.out.println(reverse);
		
		//System.out.println(s.join("=","2025","2","5"));
		

	}

}
