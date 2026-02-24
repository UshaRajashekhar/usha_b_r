package com.usha.java8interviewQuestions;

import java.util.Comparator;
import java.util.List;

public class MaximumAndMinimum {
public static void main(String[] args) {
	List<Integer> list=List.of(10,5,8,50,45,15,85);
	Integer s=list.stream().max(Comparator.naturalOrder()).get();
	System.out.println("Max Value "+s);
	Integer minvalue=list.stream().min(Comparator.naturalOrder()).get();

	System.out.println("Min Value "+minvalue);
}
}
