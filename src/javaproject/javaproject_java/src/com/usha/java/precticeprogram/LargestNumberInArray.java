package com.usha.java.precticeprogram;

import java.util.Arrays;
import java.util.stream.Collectors;

public class LargestNumberInArray {
	
	public static void main(String[] args) {

		int arr[]= {10,50,5,80,100,10};
		Arrays.sort(arr);
		System.out.println("largest number is "+arr[arr.length-1]);
		System.out.println("largest number is "+arr[arr.length-2]);
		System.out.println("largest number is "+arr[arr.length-3]);
		
		int largest=0;
		for(int i=0;i<arr.length;i++) {
			for(int j=1;j<arr.length;j++) {
				if(arr[i]>arr[j]) {
					largest=arr[i-2];
				}
			}
		}
		System.out.println(largest);
		int max=Arrays.stream(arr).max().getAsInt();
		System.out.println(max);
		int largestnum=Arrays.stream(arr).distinct().boxed().sorted((a,b)->b-a).skip(1).findFirst().get();
		System.out.println("seccond largest number "+largestnum);
		
	}
}
