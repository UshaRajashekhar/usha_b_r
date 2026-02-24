package com.usha.javaeightfeatures;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortingWordsusingjavaeight {
	public static void main(String[] args) {
		Integer i[]= {10,30,20,80};
		List<Integer>list =Arrays.asList(i);
		List<Integer>sortedlist=list.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		System.out.println(sortedlist);
		
	}

}
