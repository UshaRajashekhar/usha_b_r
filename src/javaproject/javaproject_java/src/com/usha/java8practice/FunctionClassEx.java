package com.usha.java8practice;

import java.util.function.BiFunction;
import java.util.function.Function;

public class FunctionClassEx {
	public static void main(String[] args) {
		Function<Integer,Integer> sum=a->a+a;
		System.out.println(sum.apply(10));
		BiFunction<Integer, Integer, Integer> bf=(a,b)->(a+b);
		System.out.println(bf.apply(50, 25));
		
		
		
	}

}
