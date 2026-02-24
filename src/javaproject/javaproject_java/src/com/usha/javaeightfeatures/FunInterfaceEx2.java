package com.usha.javaeightfeatures;

import java.util.List;
import java.util.function.Function;

public class FunInterfaceEx2 {

	public static void main(String[] args) {
System.out.println("=====using inline lambda in function interface=========");
	List<String> list=List.of("java","program");	
	list.stream().map(sl->sl.length()).forEach(System.out::println);
	
	System.out.println("=====using inline lambda in function interface=========");
	List<String> list1=List.of("java","program");
	Function<String,Integer> f= n-> n.length();
	list1.stream().map(f).forEach(System.out::println);
	
	

	}

}
