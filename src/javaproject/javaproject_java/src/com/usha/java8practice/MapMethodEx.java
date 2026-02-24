package com.usha.java8practice;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

public class MapMethodEx {
	public static void main(String[] args) {
		List<Integer> list1= List.of(1,2,3,4,6);
		List<Integer> list2=List.of(4,5,6,7,8);
		List<Integer>  values=list1.stream().map(l1->list2.contains(l1)?l1:null).distinct().filter(l1->Objects.nonNull(l1)).toList();
		System.out.println(values);
		
		List<Integer> flatvalues= list1.stream().flatMap(f->list2.contains(f)?Stream.of(f):Stream.empty()).toList();
		System.out.println(flatvalues);
		
	}

}
