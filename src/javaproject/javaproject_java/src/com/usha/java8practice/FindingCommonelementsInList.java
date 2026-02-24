package com.usha.java8practice;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FindingCommonelementsInList {
	public static void main(String[] args) {
		List<Integer> list1=List.of(1,2,3,4,5,6);
		List<Integer> list2=List.of(4,5,6,7,8);
		List<Integer> common=list1.stream().filter(list2::contains).collect(Collectors.toList());
		System.out.println(common);
	
		List<Integer> resultCommon=new ArrayList<>(list1);
		resultCommon.retainAll(list2);
		System.out.println("resultCommon ::"+resultCommon);
		
		List<Integer>  comResult=list1.stream().map(i-> list2.contains(i)?i:null).distinct().filter(i->Objects.nonNull(i)).toList();
		System.out.println("comResult"+comResult);
		
		List<Integer>  flatMapcommon =list1.stream().flatMap(i -> list2.contains(i) ? Stream.of(i) : Stream.empty()).toList();

		System.out.println("flatMapcommon::"+flatMapcommon);
		
		
		List<Integer>  groupByCommon =
		        Stream.concat(list1.stream(), list2.stream())
		              .collect(Collectors.groupingBy(i -> i, Collectors.counting()))
		              .entrySet()
		              .stream()
		              .filter(e -> e.getValue() > 1)
		              .map(Map.Entry::getKey)
		              .toList();

		System.out.println("groupByCommon::"+groupByCommon);


		
		
	        
	        
	        

		

		
		
	}

}
