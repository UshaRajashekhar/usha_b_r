package com.usha.Arrays;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class DuplicateArray {

	public static void main(String[] args) {

		int num[]= {2,2,3,3,3,4,5,5};
		int index=1;
		for(int i=1;i<num.length;i++) {
			if(num[i]!=num[i-1]) {
				num[index++]=num[i];
			}
		}
		System.out.println("array length : "+  index);
		for(int i=0;i<index;i++) {
			System.out.println(num[i]+"");
		}
		
		System.out.println("Removing Duplicate Values Using Java 8");
		List<Integer> list=new ArrayList<>(List.of(2,2,3,3,5,5,5,6,7,6));
		List<Integer> list1=list.stream().map(n->(n)). distinct().collect(Collectors.toList());
		System.out.println(list1);
		
		
	}

}
