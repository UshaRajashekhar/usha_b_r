package com.usha.Arrays;

public class RevisonOfArray {
	public static void main(String[] args) {
		System.out.println("1-D Array");
		int arr[]=new int[3];
		arr[0]=10;
		arr[1]=20;
		arr[2]=30;
		System.out.println(arr.length);
		System.out.println(arr[0]);

		for(int i=0;i<arr.length;i++) {
			
			System.out.println(arr[i]);

		}
		System.out.println("2-D Array");
		int arr2d[][]=new int [2][2];
		arr2d[0][0]=100;
		arr2d[0][1]=200;
		arr2d[1][0]=300;
		arr2d[1][1]=400;
		System.out.println(arr2d[0][1]);
		for(int i=0;i<arr2d.length;i++) {
			for(int j=0;j<arr2d.length;j++) {
				System.out.println(arr2d[i][j]);
			}
		}
		
	
		
	}
}
