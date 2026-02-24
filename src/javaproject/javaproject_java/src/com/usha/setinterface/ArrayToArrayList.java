package com.usha.setinterface;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ArrayToArrayList {
	public static void main(String[] args) {
		Integer arr[]= {1,2,6,5,4};
		ArrayList<Integer> list=new ArrayList<>(Arrays.asList(arr));
		System.out.println(list);
		
		List<Integer> slist=new ArrayList<>();
		Collections.addAll(slist, arr);
		System.out.println(slist);
		
		ArrayList<Integer> arrlist=new ArrayList<>();
		arrlist.add(10);
		arrlist.add(50);
		arrlist.add(20);
		arrlist.add(70);
		arrlist.toArray();
		for(Integer i:arrlist) {
			System.out.println(i);
		}


	}

}
