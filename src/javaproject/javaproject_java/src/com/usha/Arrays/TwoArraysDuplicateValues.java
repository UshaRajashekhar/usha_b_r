package com.usha.Arrays;

import java.util.HashSet;
import java.util.Set;

public class TwoArraysDuplicateValues {
	public static void main(String[] args) {
		
		int arr1[]= {10,30,50,80};
		int arr2[]= {60,10,30,10,50};
		        Set<Integer> set = new HashSet<>();
		        for (int num : arr1) {
		            set.add(num);
		        }
		        Set<Integer> duplicates = new HashSet<>();
		        for (int num : arr2) {
		            if (set.contains(num)) {
		                duplicates.add(num);
		            }
		        }
		        System.out.println("Duplicate elements: " + duplicates);
		    }
		}

	




