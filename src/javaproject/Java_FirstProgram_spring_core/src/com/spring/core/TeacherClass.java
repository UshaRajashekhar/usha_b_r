package com.spring.core;

public class TeacherClass {
	String tname;
	String subject;
	public String getTname() {
		return tname;
	}
	public void setTname(String tname) {
		this.tname = tname;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public void getTeacher() {
		System.out.println("Teacher Name :: "+tname+" Subject Name ::"+subject);
	}
}
