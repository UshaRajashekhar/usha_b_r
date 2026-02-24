package com.usha.java.patternsolving;

public class Pattern1 {
	public static void main(String[] args) {
		int n=6;
		System.out.println("-----------Square pattern-------------");
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		System.out.println("--------half-piromid-----------");
		for(int k=1;k<=n;k++) {
			for(int l=1;l<=k;l++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		System.out.println("--------decresing half-piromid-----------");
		for(int k=1;k<=n;k++) {
			for(int l=k;l<=n;l++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}

}
