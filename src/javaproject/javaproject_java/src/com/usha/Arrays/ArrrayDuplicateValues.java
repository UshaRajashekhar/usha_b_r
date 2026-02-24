package com.usha.Arrays;

import java.util.Arrays;

public class ArrrayDuplicateValues {
	public static void main(String[] args) {
		System.out.println("Printing duplicate element in the ");
		int arr[] = { 1, 0, 2, 5, 1, 0, 2, 3 };
		//Arrays.sort(arr);
		//System.out.println(Arrays.toString(arr));

		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] == arr[j]) {
					System.out.println( arr[i]);
					//break;
				}
			}
		}

		System.out.println("unique element in the array");
		for (int i = 0; i < arr.length; i++) {
			int count = 0;
			for (int j = 0; j < arr.length; j++) {
				if (arr[i] == arr[j]) {
					count++;
				}
			}
			if (count == 1) {
				System.out.println(arr[i]);
			}
		}

	}
}
