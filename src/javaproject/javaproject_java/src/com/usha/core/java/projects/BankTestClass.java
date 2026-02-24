package com.usha.core.java.projects;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import com.usha.core.java.projects.constats.BankConstants;
import com.usha.core.java.projects.model.Student;
import com.usha.core.java.projects.serviceimpl.UserDetailsServiceImpl;
import com.usha.core.java.projects.serviceimpl.StudentServiceImpl;
import com.usha.core.java.projects.util.FileWriteUtil;
import com.usha.core.java.projects.util.ServiceImplUtil;

public class BankTestClass extends BankDetails {


	public BankTestClass(String name, int age, double balance, double wdamount) {
		super(name, age, balance, wdamount);
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		
		UserDetailsServiceImpl.userDetailsServiceImpl();
		
		StudentServiceImpl.studentService();
		
		
		
	}

}
