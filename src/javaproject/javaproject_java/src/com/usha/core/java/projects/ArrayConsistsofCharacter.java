package com.usha.core.java.projects;

import java.util.Arrays;

public class ArrayConsistsofCharacter {

	public static void main(String[] args) {
		int arr1[]= {1,2,3,4,5};
		int arr2[]= {4,5,6,7,8};
		int temp[]=new int[arr1.length];
		int a=0;
		for(int i=0;i<arr1.length;i++) {
			for(int j=0;j<arr2.length;j++) {
				if(arr1[i]==arr2[j]) {
					System.out.println(arr1[i]);
					//temp[a]=arr1[i];
					//a++;
				}
			}
		}
		
		//System.out.println(Arrays.toString(temp));
	}

}
