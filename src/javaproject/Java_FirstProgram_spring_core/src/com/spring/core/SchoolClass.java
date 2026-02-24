package com.spring.core;

public class SchoolClass {
	String scname;
	StudentClass student;
	LaibraryClass laibrary;
	TeacherClass teacher;
	public SchoolClass(StudentClass student, LaibraryClass laibrary, TeacherClass teacher, String scname) {
		this.student = student;
		this.laibrary = laibrary;
		this.teacher = teacher;
		this.scname=scname;
	}
	public StudentClass getStudent() {
		return student;
	}
	public LaibraryClass getLaibrary() {
		return laibrary;
	}
	public TeacherClass getTeacher() {
		return teacher;
	}
	public void getSchoolDetails() {
		System.out.println("School Name :: "+scname);
		laibrary.getLaibrary();
		teacher.getTeacher();
		
	}
	
	

}
