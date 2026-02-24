package com.usha.javaeightfeatures;

import java.util.Arrays;
import java.util.Optional;
import java.util.OptionalInt;

public class FindingMinvalue {

	public static void main(String[] args) {
		Integer  i[]= {10,30,8,5,90,75,2};
		Optional<Integer> op=Arrays.stream(i).min((x,y)->x.compareTo(y));
		System.out.println("minimum value ::"+op.get());
		System.out.println("minimum value ="+Arrays.stream(i).min((k,l)->k.compareTo(l)).get());
		System.out.println("===============");
		
		Optional<Integer> maxvalue= Arrays.stream(i).max((a,b)->a.compareTo(b));
		System.out.println("Maximum value " + maxvalue.get());
		System.out.println("minimum value is ::"+Arrays.stream(new int[] {12,45,23,49,8,65,87}).min().getAsInt());
		System.out.println("Maximum value "+Arrays.stream(new int [] {20,50,60,90,10}).max().getAsInt());
		System.out.println("===============");

		int arr[]= {120,100,90,500,60};
		OptionalInt value =Arrays.stream(arr).max();
		System.out.println("max value is "+value.getAsInt());
		long countofvalue=Arrays.stream(arr).count();//count of total elements in array
		System.out.println(countofvalue);
		int sumofvalue=Arrays.stream(arr).sum();		
		System.out.println(sumofvalue);//sum of elements in array
		
		System.out.println("=================");
		 Integer array1[]= {3,4,5,4};
	      Integer sum = Arrays.stream(arr).reduce(0, (a, b) -> a+b);
	      System.out.println("sum of elements using reduce() "+sum);
	      
	      Integer counts =Arrays.stream(array1).mapToInt(Integer :: intValue).sum();
	      System.out.println("count of value using map : "+ counts);
	      
	      
	}

}
