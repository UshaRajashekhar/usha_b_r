package com.usha.Arrays;

import java.util.Arrays;

public class ArraysUniqueElements {
	public static void main(String[] args) {
		int arr[]= {1,5,1,3,6,5,6};
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]==arr[j]) {
					System.out.println(arr[i]);
				}
				
			}
		}
		
		Object obj[]=Arrays.stream(arr).distinct().boxed().toArray();
		System.out.println(Arrays.toString(obj));
		

	}

}
