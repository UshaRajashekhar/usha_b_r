package com.usha.java8practice;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FLATMAPex {
	public static void main(String[] args) {
		//List<List<Integer>> list= Arrays.asList(Arrays.asList(1,4,2,7,5),
			//	Arrays.asList(80,30,100,50,60));
		List<Integer> li=Arrays.asList(1,4,2,7,5);
		List<Integer> list1=Arrays.asList(80,30,100,50,60);
		
		List<List<Integer>> result=Arrays.asList(li,list1);
		System.out.println(result);
		List<Integer> finalresult=result.stream().flatMap(List::stream).sorted().collect(Collectors.toList());
		System.out.println(finalresult);
	}

}
