package com.usha.javaeightfeatures;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FunctionalInterfaceFunction {

	public static void main(String[] args) {
//finding length of string using function in function interface
		String str="never stop until you are proud";
		Function<String,Integer> lengthofstr=s-> s.length();
		System.out.println(lengthofstr.apply(str));
		
		System.out.println("=====Integer list========");
		List<Integer> l= List.of(10,20,50);
		l.stream().forEach(System.out::println);
		System.out.println("=====String list========");

		List<String> slist=List.of("java","dbms","sql","spring");
		slist.stream().map(s1->s1.length()).forEach(System.out::println);
		slist.stream().forEach(System.out::println);
		List<Integer> lobj=slist.stream().map(s1-> s1.length()).collect(Collectors.toList());
		System.out.println("=============="+lobj);
		 
	}

}
