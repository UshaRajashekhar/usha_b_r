package com.usha.java8practice;

import java.util.HashSet;
import java.util.Set;

public class RetainAllMethodEx {
	public static void main(String[] args) {
		System.out.println("finfing common integer vaules in the set using retainAll()");
		Set<Integer> s= new HashSet<>(Set.of(1,2,3,4,5));
		Set<Integer> set=Set.of(3,4,5,6,8);
		s.retainAll(set);
		System.out.println(s);
		//Set<Integer> Commonelements=new HashSet<>(s);
	//	Commonelements.retainAll(set);
		//System.out.println(Commonelements);
		
		System.out.println("finding common string vaules in the set using retainAll()");
		
		Set<String> string1=Set.of("java","sql","python","dbms","spring");
		Set<String> string2=Set.of("spring","docker","git","python","java");
		Set<String> values=new HashSet<>(string1);
		values.retainAll(string2);
		System.out.println(values);
		
		
		

	}

}
