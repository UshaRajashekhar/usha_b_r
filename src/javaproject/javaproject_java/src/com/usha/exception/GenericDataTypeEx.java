package com.usha.exception;

import java.util.ArrayList;
import java.util.List;

public class GenericDataTypeEx {

	public static void main(String[] args) {

		List<String> list = new ArrayList<>();
		list.add("USHA");
		list.add("SNR");
		//list.add(10);
		//list.add(12.12f);
		//list.add(20.02); // taking b default Double we didn't mentioned f.
		//list.add(true);
		
		System.out.println(list);
		
	  listUtil(list);
	  System.out.println("passing integer to forEach loop");
	 List<Integer> list1=  List.of(12,34,56,78);
	  listUtil(list1);

	}

	private static <T> void listUtil(List<T> list) {
		for(T t:list) {
			System.out.println("String value ::"+t);
		
	}
		
	}

}
