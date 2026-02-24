package com.usha.javaeightfeatures;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FlatMapEx2 {
	public static void main(String[] args) {
		List<String[]> arrlist= List.of(new String[]{"java","python"},new String[] {"sql","dbms"} );
		
		
		List<String>list=arrlist.stream().flatMap(Arrays::stream).collect(Collectors.toList());
		System.out.println(list);
		
		
	}

}
