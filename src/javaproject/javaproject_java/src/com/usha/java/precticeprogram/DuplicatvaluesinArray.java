package com.usha.java.precticeprogram;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class DuplicatvaluesinArray {

	public static void main(String[] args) {

		int arr1[] = { 10, 20, 30, 40, 50 };
		int arr2[] = { 40, 50, 10, 60, 70 };

		int temp[] = new int[arr1.length + arr2.length];
		for (int i = 0; i < arr1.length; i++) {
			temp[i] = arr1[i];

		}
		int k = arr1.length;
		for (int j = 0; j < arr2.length; j++) {
			temp[k] = arr2[j];
			k++;
		}
		System.out.println(Arrays.toString(temp));
		Set<Integer> list = new HashSet<>();
		int[] duplicate = new int[5];
		for (int i = 0; i < temp.length; i++) {
			for (int j = i + 1; j < temp.length; j++) {
				if (temp[i] == temp[j]) {
					System.out.println(temp[i]);
					// ======================
					list.add(temp[i]);
					duplicate[i] = temp[i];
				}
			} // j for loop
		} // i for loop

		int[] resultArrObj = list.stream().mapToInt(Integer::intValue).toArray();
		System.out.println("Array Result array object :: " + Arrays.toString(resultArrObj));
		System.out.println("duplicate an array :: " + Arrays.toString(duplicate));
		List<Integer> listDuplicate = new ArrayList<>();

		for (int i = 0; i < duplicate.length; i++) {
			if (duplicate[i] != 0) {
				listDuplicate.add(duplicate[i]);
			}
		}
		System.out.println(listDuplicate);
		System.out.println("List convert to Array usig java8");
		List<Integer> findOutDulicateResult = listDuplicate.stream().collect(Collectors.toList());
		System.out.println("Find out Duplicate Elements :: " + findOutDulicateResult);
		Object[] objArr = list.toArray();
		System.out.println(Arrays.toString(objArr));
		System.out.println("======using java 8 feature to find duplicate integer============");
		Arrays.stream(temp).distinct().forEach(System.out::println);

		System.out.println("========another way to find duplicates in java8 ============");
		Set<Integer> set = new HashSet<>();
		//avoiding duplicate array
		int[] resultArray = Arrays.stream(temp).filter(n -> !set.add(n)).toArray();

		System.out.println("Result Array::" + Arrays.toString(resultArray));

	}

}
