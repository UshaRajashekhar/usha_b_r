package com.spring.core;

public class LaibraryClass {
	int bookid;
	String bookname;
	StudentClass student;
	public int getBookid() {
		return bookid;
	}
	public void setBookid(int bookid) {
		this.bookid = bookid;
	}
	public String getBookname() {
		return bookname;
	}
	public void setBookname(String bookname) {
		this.bookname = bookname;
	}
	public StudentClass getStudent() {
		return student;
	}
	public void setStudent(StudentClass student) {
		this.student = student;
	}
		public void getLaibrary() {
			System.out.println("Book Id :: "+bookid+" BookName :: "+ bookname);
			//student.getStudent();
			
		}

}
