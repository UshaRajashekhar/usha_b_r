package com.usha.core.java.projects.serviceimpl;

import java.util.List;

import com.usha.core.java.projects.constats.BankConstants;
import com.usha.core.java.projects.model.Student;
import com.usha.core.java.projects.util.FileWriteUtil;
import com.usha.core.java.projects.util.ServiceImplUtil;

public class StudentServiceImpl {
	

	public static void studentService() {
		Student s1= new Student(1111,"sone", 20);
		Student s2= new Student(2222,"stwo", 24);
		Student s3= new Student(3333,"sthree", 22);
		List<Student>	listStudnet= ServiceImplUtil.serviceImplementation(s1, s2,s3);
		
		System.out.println("Writing  students files here.....");
	    FileWriteUtil.fileWriter(BankConstants.STUDENT_FILE_NAME, listStudnet);
		
		System.out.println(" Read the students from a file......");
		FileWriteUtil.fileReader(BankConstants.STUDENT_FILE_NAME);
		
	}

}
