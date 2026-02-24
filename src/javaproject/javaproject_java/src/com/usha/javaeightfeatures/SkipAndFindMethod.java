package com.usha.javaeightfeatures;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class SkipAndFindMethod {

	public static void main(String[] args) {

		List<Integer> list=Arrays.asList(60,20,30,40,50,80,100);

		List<Integer> lresult = list.stream().limit(5).collect(Collectors.toList());//limit used set limit for result how much we need 
		System.out.println(lresult);
		List<Integer> sresult = list.stream().skip(3).collect(Collectors.toList());//skip used skip the values from  given index number
		System.out.println(sresult);
		Optional<Integer> findresult = list.stream().findAny();
		System.out.println(findresult);

	}

}
