package com.usha.javaeightfeatures;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
 class LambdaExpression11 {
	
	public static void main(String[] args) {
		Integer[] i= {10,20,30,10,30,10,20,50,60};
		List<Integer>list=Arrays.asList(i);
		Set<Integer>set=new HashSet<>();
		Set<Integer>set1=new HashSet<>();
		list.forEach(s->{
			if(!set.add(s)) {
				set1.add(s);
			}
		});
		System.out.println(list);
		System.out.println(set);
		System.out.println(set1);
		
		

	}

}
