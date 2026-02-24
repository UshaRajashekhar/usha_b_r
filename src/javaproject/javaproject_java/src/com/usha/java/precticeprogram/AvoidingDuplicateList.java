package com.usha.java.precticeprogram;

import java.util.ArrayList;
import java.util.List;

public class AvoidingDuplicateList {

	public static void main(String[] args) {
		int a[]= {10,20,30,40,20,10,50,100,10,20};
		List<Integer> list=new ArrayList<>();
		for(Integer i:a) {
			if(!list.contains(i)) {
				list.add(i);
			}
		}
		System.out.println(list);
		
		
	}

}
