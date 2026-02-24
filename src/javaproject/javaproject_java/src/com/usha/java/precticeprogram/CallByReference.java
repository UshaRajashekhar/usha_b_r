package com.usha.java.precticeprogram;

public class CallByReference {
	int num=20;
	void show(CallByReference cr) {
		int a=cr.num+num;
		System.out.println(a);
	}
	public static void main(String[] args) {
		int num=10;
		CallByReference cr=new CallByReference();
		cr.num=cr.num+num;
		System.out.println(cr.num);
		cr.show(cr);
	}

}
