package com.usha.javaeightfeatures;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Stream;

public class StramOptionalClass {
	public static void main(String[] args) {
		
		List<String> list= Arrays.asList("peace","belive","trust","happiness");
		Stream<String> s=list.stream();
		s.forEach(System.out::println);
		System.out.println("<---------iterator----->");
		Iterator<String> itr=list.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
			
				}
		System.out.println("----parallel stream-----");
		Stream<String> parallelobj= list.parallelStream();
		parallelobj.forEach(System.out::println);
		System.out.println("----Arrays stream-----");

		String str[]= {"apple","banana","apple","orange","apple","banana"};
		Arrays.stream(str);
		Arrays.stream(str).forEach(System.out::println);

		List<String> sobj=Arrays.asList(str);
		System.out.println(sobj);
		System.out.println("----distinct to avoide duplicate values  -----");
		Arrays.stream(str).distinct().forEach(System.out::println);

		


	}

}
