package com.usha.java.precticeprogram;

import java.util.Scanner;

public class PrimeNumberProgram {
	public static void main(String[] args) {
		/*
		 * Scanner sc = new Scanner(System.in); System.out.println("enter the number");
		 * int n=sc.nextInt(); boolean isPrime=true; if(n<=1) { isPrime=false; }else {
		 * for(int i=2;i<=Math.sqrt(i);i++) { if(n%2==0) { isPrime=false; break; } } }
		 * if(isPrime) { System.out.println("prime number"); }else {
		 * System.out.println("not a prime"); }
		 * 
		 */
		/*
		 * System.out.println("Checking Number is Add or Even"); Scanner s = new
		 * Scanner(System.in); System.out.println("enter a number"); int
		 * num=s.nextInt(); System.out.println(num%2==0?"even":"odd");
		 */
		
		System.out.println("Armstrong Number");
		Scanner as = new Scanner(System.in);
		int armstrong=as.nextInt();
		int temp=armstrong,sum=0;
		while(armstrong!=0) {
			int digit=armstrong%10;
			sum+=digit*digit*digit;
			armstrong/=10;
		}
		System.out.println(temp==sum?"Armstrong":"not Armstrong");
	}

}
