package com.usha.Arrays;

import java.util.Arrays;
import java.util.Scanner;

class Student {
	String sname;
	int regno;

	public Student(String sname, int regno) {
		super();
		this.sname = sname;
		this.regno = regno;
	}

	public String getSname() {
		return sname;
	}

	public int getRegno() {
		return regno;
	}

	@Override
	public String toString() {
		return "Student [sname=" + sname + ", regno=" + regno + "]";
	}

}

public class ArraysObjectClass {
	public static void main(String[] args) {

		// className obj[]= new className[size];
		String str[] = new String[3];
		str[0] = "SNRaju";

		Scanner sc = new Scanner(System.in);
		String name = null;
		int rollNo = 0;
		Student s = null;
		Student std[] = new Student[3];
		System.out.println("Please enter  3 Students Name and roll No's ");
		for (int i = 0; i <3; i++) {
			System.out.println("Please enter Student Name::");
			name = sc.next();
			System.out.println("Please enter Roll No::");
			rollNo = sc.nextInt();

			s = new Student(name, rollNo);
			std[i] = s;
		}

		// Student s1=new Student("Usha", 111);
		// Student s2=new Student("Priya", 222);
		// Student s3=new Student("RagaSpandana", 333);

		// Student std[]=new Student[3];
		// std[0]=s1;
		// std[1]=s2;

		System.out.println(Arrays.toString(std));

		for (Student s2 : std) {
			System.out.println("Student Name::" + s2.getSname() + "->" + " Roll No::" + s2.getRegno());
		}
		System.out.println("=====using for-loop=======");
		for (int i = 0; i < std.length; i++) {
			System.out.println(std[i].getSname() + "::" + std[i].getRegno());
		}

	}

}
