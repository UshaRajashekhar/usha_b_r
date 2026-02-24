package com.usha.javaeightfeatures;

import java.util.function.Function;
import java.util.function.Predicate;

public class FunctionInterfaceEx {
	public static void main(String[] args) {
		Predicate<Integer> p=s->s<10;
		System.out.println(p.test(20));
		Function <Integer,Integer>f=n->(n*10);{
			System.out.println(f.apply(20));
		}
		
		Predicate<Integer> age=a->a>18;
		
		boolean result=age.test(10);
		System.out.println(result);
		
		Function <Integer,Integer>ageresult=(eligible)->{
		if(age.test(eligible)) {
			System.out.println("elligble for vote "+eligible);
		}else {
			System.out.println("not eligble for vote "+eligible);
			
		}

		return eligible;
		};
		System.out.println(ageresult.apply(10));

	}

}
