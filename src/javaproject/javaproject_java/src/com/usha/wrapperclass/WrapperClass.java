package com.usha.wrapperclass;

public class WrapperClass {
	public static void main(String[] args) {
		System.out.println("converting pdt to wrapperclass");
		
		Integer a=10;
		int b=a;
		System.out.println(b);
		System.out.println("converting wrapperclass to pdt ");

		Integer obj = Integer.valueOf(20);
		int c = obj.intValue();
		System.out.println(c);

	}

}
