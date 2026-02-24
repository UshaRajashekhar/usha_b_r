package com.usha.java.patternsolving;

public class NumberPattern {
	public static void main(String[] args) {
		
		System.out.println("number trinagle ");
		for(int i=0;i<5;i++ ) {
			for(int j=0;j<=i;j++) {
				System.out.print(i+1);
			}
			System.out.println();
		}
		System.out.println("number trinagle with zero");

		for(int i=0;i<5;i++ ) {
			for(int j=0;j<=i;j++) {
				if(i+1<=10) {
					System.out.print(0);
				}
				System.out.print(i+1);
			}
			System.out.println();
		}
		
		System.out.println("number square ");
		for(int a=0;a<6;a++) {
			for(int b=1;b<6;b++) {
				System.out.print(a+b+" ");
			}
			System.out.println();
		}
		

		System.out.println("number square with zero ");
		for(int a=0;a<6;a++) {
			for(int b=1;b<6;b++) {
				if(a+b<10) {
					System.out.print(0);
				}
				System.out.print(a+b+" ");
			}
			System.out.println();
		}

		System.out.println("number square ");
		for(int a=0;a<6;a++) {
			for(int b=0;b<6;b++) {
				
				System.out.print(a+1+" ");
			}
			System.out.println();
		}
		
		System.out.println("number multiplication on  square pattern");
		for(int a=1;a<6;a++) {
			for(int b=1;b<6;b++) {
				
				System.out.print(a*b+" ");
			}
			System.out.println();
		}
	}

}
