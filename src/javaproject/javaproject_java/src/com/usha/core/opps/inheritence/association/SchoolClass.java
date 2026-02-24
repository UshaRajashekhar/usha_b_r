package com.usha.core.opps.inheritence.association;

public class SchoolClass {
	private String scname;
	Student student;
	
	public SchoolClass(String scname, Student student) {
		super();
		this.scname = scname;
		this.student = student;
	}

	public String getScname() {
		return scname;
	}

	public Student getStudent() {
		return student;
	}

	public static void main(String[] args) {
		Student s= new Student ("usha",111);
		//SchoolClass sc= new SchoolClass("G,H,S",s);
		//System.out.println(sc.getScname()+"::"+sc.getStudent().getSname()+"::"+sc.getStudent().getRgnum());
		System.out.println(s.getRgnum()+"::"+s.getSname());
	}

}
