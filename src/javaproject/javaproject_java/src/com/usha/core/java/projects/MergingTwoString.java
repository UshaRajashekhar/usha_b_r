package com.usha.core.java.projects;

import java.util.Arrays;
import java.util.stream.IntStream;

public class MergingTwoString {

	public static void main(String[] args) {
		int arr[]= {1,2,3,4,5}; 
		int arr1[]= {6,7,8,9};
		System.out.println("orginal an array :: "+Arrays.toString(arr));
		int temp[]= new int[arr.length];
		int j=0;
		for(int i=arr.length-1; i>=0;i--) {
		//	System.out.println(arr[i]);
			temp[j]=arr[i];
			j++;
		}
		
		System.out.println("reverse an array :: "+Arrays.toString(temp));
		int  mergedArr[]=IntStream.concat(Arrays.stream(arr), Arrays.stream(arr1)).toArray();
		
		System.out.println("Merged an array:: "+Arrays.toString(mergedArr));
		
	

	}

}
