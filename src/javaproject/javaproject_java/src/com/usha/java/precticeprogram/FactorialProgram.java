package com.usha.java.precticeprogram;

public class FactorialProgram {
	public static int factorila(int a) {
		if(a==0) {
			return 1;
		}
		return a*(factorila(a-1));
	}
	public static void main(String[] args) {
		int b=5;
		long fact=1;
		for(int i=1;i<=b;i++) {
			fact*=i;
		}
		System.out.println(fact);
		
		System.out.println("using reccursion ");
		System.out.println("faactorial  is "+factorila(6));
	}

}
