package com.usha.java.precticeprogram;

import java.util.Arrays;

public class DubbleArrayToSingleArray {
	public static void main(String[] args) {
		int arr1[] = { 1, 2, 3, 4, 5 };
		int arr2[] = { 5, 6, 2, 4, 9 };
		int temp[] = new int[arr1.length + arr2.length];
		for (int i = 0; i < arr1.length; i++) {
			temp[i] = arr1[i];
		}
		
		for(int j=0; j<arr2.length;j++) {
			 temp[arr1.length+j]=arr2[j];
		}
		
		System.out.println("before  an array ::"+Arrays.toString(temp));
		
		Arrays.sort(temp);
		System.out.println("after sorting an array :: "+Arrays.toString(temp));
		int num=0;
		for(int i=0; i<temp.length-1;i++) {
			if(temp[i]!=temp[i+1]) {
				temp[num]=temp[i];
				num++;
				
		}
		}
		 // Add last element
        temp[num] = temp[temp.length - 1];
        num++;
		
        System.out.println("After removing duplicates:");
        for (int i = 0; i < num; i++) {
            System.out.print(temp[i] + " ");
        }
        
   
			
			
		
		
		
	}

	}
