package com.usha.javaeightfeatures;

import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.Predicate;

public class Bifunctional {
	public static void main(String[] args) {
		Predicate<Integer> p=sum->sum>20;{
			System.out.println(p.test(15));
			BiPredicate<Integer,Integer> bp=(a,b)->(a>=b);{
				System.out.println(bp.test(10, 30));
			}
		}
		BiFunction<String,String,String> bf=(s1,s2)-> s1.concat(" "+s2);
		System.out.println(bf.apply("Usha", "Rajashekhar"));
	}

}