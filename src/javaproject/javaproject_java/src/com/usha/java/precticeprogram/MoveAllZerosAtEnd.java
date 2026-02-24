package com.usha.java.precticeprogram;

import java.util.Arrays;

public class MoveAllZerosAtEnd {
	public static void main(String[] args) {
		int arr[]= {1,0,4,0,0,5};
		int i =0;
		while(i<arr.length-1) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]==0) {
					int temp=arr[i];
					arr[j]+=temp;
					arr[i]=arr[j]-temp;
					arr[j]-=arr[i];
				}
			}
			i++;
		}
		System.out.println(Arrays.toString(arr));
	}
}
