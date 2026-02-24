package com.usha.java8interviewQuestions;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortingList {
public static void main(String[] args) {
	List<Integer> list=List.of(4,10,2,8,3,6,1);
	List<Integer> result =list.stream().sorted().collect(Collectors.toList());
	System.out.println(result);
	list.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
}
}
