package com.usha.core.java.projects;
import java.util.Arrays;
import java.util.stream.IntStream;
public class ReverseArray {
	public static void main(String[] args) {
		int a[]= {10,20,30,40};
		int j=0;
		int temp[]=new int[a.length];
		for(int i=a.length-1;i>=0;i--) {
			temp[j]=a[i];
			j++;
		}
System.out.println("Original String ="+Arrays.toString(a));
System.out.println("Reversed  String ="+Arrays.toString(temp));
		int finalArray[]=IntStream.concat(Arrays.stream(a), Arrays.stream(temp)).toArray();
		System.out.println(Arrays.toString(finalArray));
	}
}
