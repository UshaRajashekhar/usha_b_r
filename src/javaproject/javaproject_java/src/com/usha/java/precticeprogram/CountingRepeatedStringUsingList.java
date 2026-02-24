package com.usha.java.precticeprogram;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class CountingRepeatedStringUsingList {

	public static void main(String[] args) {

		String str = "apple banana apple apple orange";
		String s[] = str.split(" ");
		List<String> list = Arrays.asList(s);
		List<String> duplicateList = new ArrayList<>();

		for (String word : list) {

			if (!duplicateList.contains(word)) { // avoiding recounting
				int countRepeatWord = 0;
				for (String w : list) {
					if (w.equals(word)) {
						countRepeatWord++;
					}
				}
				System.out.println(word + " " + countRepeatWord);

			} // if
			
			duplicateList.add(word);

		} // 1st for loop

	}// main

}// class