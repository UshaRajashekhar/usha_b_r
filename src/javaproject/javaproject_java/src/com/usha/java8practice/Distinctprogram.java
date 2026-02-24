package com.usha.java8practice;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Distinctprogram {
	public static void main(String[] args) {
		List<Integer> list=Arrays.asList(10,20,10,30,20);
		List<Integer> result=list.stream().distinct().collect(Collectors.toList());//in java 8 using distinct method to avoid duplicate
		System.out.println("using distinct() in java 8 ");
		System.out.println(result);
		//using java 7 avoiding duplicates
		System.out.println(" avoiding duplicates using set in java 7 ");
		Set<Integer>  s=new HashSet<>();
		s.addAll(list);
		for(Integer i:s) {
			System.out.println(i);
		}
	}

}
