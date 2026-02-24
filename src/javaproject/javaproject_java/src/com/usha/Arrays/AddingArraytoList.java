package com.usha.Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AddingArraytoList {

	public static void main(String[] args) {
	/*	int a[]= {10,30,80,40};
		int b[]= {30,10,50,60,40};
		List<Integer> list= new ArrayList<>();
		int count=0;
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<b.length;j++) {
				if(a[i]==b[j]) {
					list.add(a[i]);
					count++;
				}
			}
		
		}
		
		int arr[]=new int[count];
		for(int i=0; i<list.size();i++) {
			arr[i]=list.get(i);
		}
		System.out.println(list);
		
		System.out.println("array values are :: "+Arrays.toString(arr));
		System.out.println("Second way using java 8 featur::");
		
		Object [] resultArray=list.stream().toArray();
		System.out.println("resultArray:: "+Arrays.toString(resultArray));
		
		 int[] reslutArrayObj=list.stream().mapToInt(Integer::intValue).toArray();
		 System.out.println("reslutArrayObj"+Arrays.toString(reslutArrayObj));
		 */
		String s="apple";
		char ch[]=s.toCharArray();
		StringBuffer sb=new StringBuffer();
		for(char c:ch) {
			if(s.indexOf(c)==s.lastIndexOf(c)) {
				System.out.println(c);
				sb.append(c);
			}
			
		}
			System.out.println("2"+"3"+2);
		//System.out.println(sb.toString());
		}

}
