package com.usha.Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class findSumArrayusingscannerEx {

	public static void main(String[] args) {
		System.out.println("please enter an array size");
		
		Scanner sc=new Scanner(System.in);
		 int n=sc.nextInt(); // here  n is array numbers
		 
		 int arr[]= new int[n];
		 System.out.println("Please enter array numbers :: ");
		 
		 for(int i=1; i<n;i++) {
			 arr[i]=sc.nextInt();
		 }
		 
		 System.out.println(Arrays.toString(arr));
		 
		 findMissingNumber(arr, n);
		

	}

	private static void findMissingNumber(int[] arr, int n) {
		
		 
		int totalNumberSum=n*(n+1)/2;
	
		int sum=0;
		for(int a:arr) {
			sum=sum+a;
		}
		
		int findMissingNo=totalNumberSum-sum;
		
		System.out.println("Find Missing Number ::"+ findMissingNo);
		
		
	}

}
