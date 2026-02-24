package com.spring.core;

public class Hello {
	private A aobj;
	private B bobj;
	public void setAobj(A aobj) {
		System.out.println("Hello-set Aobj");
		this.aobj = aobj;
	}
	public void setBobj(B bobj) {
		System.out.println("Hello set Bobj");
		this.bobj = bobj;
	}
	public void show() {
		System.out.println(aobj);
		System.out.println(bobj);
	}
	

}
