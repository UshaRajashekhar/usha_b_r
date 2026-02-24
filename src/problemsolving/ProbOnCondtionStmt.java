package problemsolving;

import java.util.Scanner;

public class ProbOnCondtionStmt {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the marks: ");
		int marks=sc.nextInt();
		if(marks>=90&& marks<=100) {
			System.out.println("A");
		}else if(marks >= 75 && marks <=89) {
			System.out.println("B");

		}else if(marks >= 60 && marks <=74) {
			System.out.println("C");

		}else if(marks >= 35 && marks <=59) {
			System.out.println("D");

		}else {
			System.out.println("Fail");
			
		}
		
		System.out.println("=========================");
		System.out.println("Eneter number 1");
		int num1=sc.nextInt();
		System.out.println("Eneter number 2");

		int num2=sc.nextInt();
		System.out.println("Eneter number 3");

		int num3=sc.nextInt();
		if(num1>num2 && num2 >num3) {
			
			System.out.println("Decresing");
			
		}else if(num1<num2 && num2<num3) {
			System.out.println("Incresing");
		}else {
			System.out.println("Neither");
		}
		
		System.out.println("=========================");

		System.out.println("Enter number 1:");
		int n1=sc.nextInt();
		System.out.println("Enter number 2:");
		int  n2=sc.nextInt();
		System.out.println("Enter number 3:");
		int  n3=sc.nextInt();
		System.out.println("Enter number 4:");
		int  n4=sc.nextInt();
		if(n1>=n2&&n1>=n3&&n1>=n4) {
			System.out.println("largest: "+n1);
			
		}else if(n2>=n3 && n2>=n4) {
			System.out.println("laarges: "+n2);
		}else if(n3>=n4) {
			System.out.println("Largest: "+n3);
		}else {
			System.out.println("Largest: "+n4);

		}
		
				System.out.println("=========================");

		System.out.println("Enter the Number : ");
		int number=sc.nextInt();
		if(number%3==0 && number%5==0) {
			System.out.println(number+" is divisible by 3 and 5");
		}else {
			System.out.println(number+ " is not divisible by 3 and 5");
		}
		
				System.out.println("=========================");

		System.out.println("Enter the Number : ");
		int a =sc.nextInt();
		if(a==0) {
			System.out.println("Zero ");

		}else if(a%2==0&& a>0) {
			System.out.println("Even Number and Positive");

		}else  {
			System.out.println("Odd Number ");

		}
		
		
	}

}
