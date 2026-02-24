package com.usha.javaeightfeatures;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FlatMapEx {
	public static void main(String[] args) {
				List<String> list=Arrays.asList("java" ,"python");
					
				List<String> result=list.stream().flatMap(l->Arrays.stream(l.split("//+s "))).collect(Collectors.toList());
				System.out.println(result);
				List<String> result1=list.stream().map(s->s.split(" ")). flatMap(Arrays::stream).collect(Collectors.toList());
				System.out.println(result1);
				
			List<Integer> number=Arrays.asList(1,2,3);
			List<String> character=Arrays.asList("u","s","h","a");
			List<String> res=number.stream().flatMap(n->character.stream().map(l->l+n)).collect(Collectors.toList());
			System.out.println(res);
			

				
				
	}

}
