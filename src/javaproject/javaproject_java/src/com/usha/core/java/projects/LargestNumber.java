package com.usha.core.java.projects;

import java.util.Arrays;

public class LargestNumber {
//
	public static void main(String[] args) {
		
		int arr[]= {12,15,16,70,14,80,90,};
		Arrays.sort(arr);		
		System.out.println(Arrays.toString(arr));
		System.out.println(arr.length);
		
		System.out.println("1st largest Number ::"+arr[arr.length-1]);
		System.out.println("2nd largest Number ::"+arr[arr.length-2]);
		System.out.println("3rd largest Number ::"+arr[arr.length-3]);
		System.out.println("===================");
		int larestnumber=0;
		for (int i = 0; i < arr.length; i++) {
			for (int j = 1; j < arr.length; j++) {
				if(arr[i]>arr[j]) {
					
					larestnumber=arr[i-2];
				}
			}
		}
		System.out.println("using for loops find largest number is :: "+larestnumber);
	}

}
