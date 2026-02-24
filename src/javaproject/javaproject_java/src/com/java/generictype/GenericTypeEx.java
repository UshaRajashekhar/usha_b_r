package com.java.generictype;

class Student<T ,S , R >{
	T t;
	S s;
	R r;
	
	Student(T t,S s, R r){
		this.t=t;
		this.s=s;
		this.r=r;

	}
	@Override
	public String toString() {
		return "Student [regno =" + t + ", name =" + s + " , last name ="+r+"]";
	}
	
}
public class GenericTypeEx {
	public static void main(String[] args) {
		Student<Integer,String,String> s=new Student<>(1,"usha","B.R");
		System.out.println(s);
	}

}
