package com.usha.java.precticeprogram;

public class IntegerPalindrome {
public static void main(String[] args) {
	int  num=323;
	int original=num;
	int reverse=0;
	while(num!=0) {
		int digit = num % 10;
	    reverse = reverse * 10 + digit;
	    num = num / 10;
	}
	if(original==reverse) {
		System.out.println(original +" given number is  plaindrome");
	}else {
		System.out.println(original +" not a palindrome");
	}
}
}
