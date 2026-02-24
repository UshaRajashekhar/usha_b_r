package com.spring.core;

public class StudentClass {
	int regno;
	String name;
	String sclass;
	
 public int setRegno(int regno) {
	 return this.regno=regno;
 }

 public String getName() {
	return name;
 }

 public void setName(String name) {
	this.name = name;
 }

 public String getSclass() {
	return sclass;
 }

 public void setSclass(String sclass) {
	this.sclass = sclass;
 }

 public int getRegno() {
	return regno;
 }
 		public void getStudent() {
 			System.out.println("Student Id :: "+ regno+" Student Name ::"+name+ " Student Class ::"+sclass);
 		}
 
 
}
