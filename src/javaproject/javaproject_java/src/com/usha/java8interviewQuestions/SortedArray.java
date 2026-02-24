package com.usha.java8interviewQuestions;

import java.util.Arrays;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import com.usha.javaeightfeatures.StramOptionalClass;

public class SortedArray {
	public static void main(String[] args) {
		int a[]= {5,7,1,3,8};
		int b[]= {2,0,6,9,10};
		System.out.println("Using concat ");

		int s[]=IntStream.concat(Arrays.stream(a), Arrays.stream(b)).sorted().toArray();
		System.out.println(Arrays.toString(s));
		System.out.println("Using Flatmap");
		int c[]=Stream.of(a,b).flatMapToInt(Arrays::stream).sorted().toArray();
		System.out.println(Arrays.toString(c));
	}

}
