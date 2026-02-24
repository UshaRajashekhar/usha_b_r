package com.usha.java.precticeprogram;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class FindMisisngNumInIntArray {
	
	public static void main(String[] args) {
		int arr[]= {12,9,10,8};
		Arrays.sort(arr);
		System.out.println(Arrays.toString(arr)); //sorting by default.
		Set<Integer> s=new HashSet<>();
		for(Integer i:arr) {
			s.add(i);
		}
		int min=8;
		int max=12;
			
		for(int a=min;a<=max;a++) {
			if(s.contains(a));
			System.out.println(a);
		}
		
	}
	

}
