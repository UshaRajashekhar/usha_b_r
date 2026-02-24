package com.usha.Arrays;

import java.util.ArrayList;
import java.util.List;

public class TwoArraysDuplicateValuesEx1 {

	public static void main(String[] args) {

		int a[]= {10,30,80,40};
		int b[]= {30,10,50,60,40};
		for(int i =0;i<a.length;i++) {
			for(int j=0;j<b.length;j++) {
				if(a[i]==b[j]) {
					System.out.println(a[i]);
				}
			}
		}
		//=============================
		System.out.println("======using list======");
		List<Integer> list=new ArrayList();
		for(int duplicate:a) {
			list.add(duplicate);
			
		}
		List<Integer> list1=new ArrayList();
		for(int num1:b) {
			if(list.contains(num1)) {
		list1.add(num1);
		}
		}
		System.out.println(list1);
	}

}
