package com.usha.java.precticeprogram;

public class FibonacciNumber {

	public static void main(String[] args) {

		int a=0;
		int b=1;
		int n=20;
		for(int i=0;i<=n;i++) {
			int c=a+b;
			System.out.println(c);
			a=b;
			b=c;
		}
	}

}
