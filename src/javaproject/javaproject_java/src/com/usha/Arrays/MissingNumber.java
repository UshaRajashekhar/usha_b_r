package com.usha.Arrays;

import java.util.Arrays;

public class MissingNumber {
	public static void main(String[] args) {
		int arr[]= {1,2,3,5};
		
		System.out.println(Arrays.toString(arr));
		missing(arr, 5);
	}
	public static void missing(int arr[],int n) {
		int total=n*(n+1)/2;
		int sum=0;
		for(int j=0;j<arr.length;j++) {
			sum+=arr[j];
		}
		int missingnum=total-sum;
		System.out.println(missingnum);
	}

}
