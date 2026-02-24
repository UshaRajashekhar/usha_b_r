package com.usha.core.java.projects.serviceimpl;

import java.util.ArrayList;
import java.util.List;

import com.usha.core.java.projects.UserDetails;
import com.usha.core.java.projects.constats.BankConstants;
import com.usha.core.java.projects.util.FileWriteUtil;
import com.usha.core.java.projects.util.ServiceImplUtil;


public class UserDetailsServiceImpl{
	
	public static void userDetailsServiceImpl() {
		UserDetails user1=new UserDetails("usha",22,10000,500);
		UserDetails user2=new UserDetails("shiva",40,10000,1000);
		List<UserDetails> list=	ServiceImplUtil.serviceImplementation(user1, user2);
		
		FileWriteUtil.fileWriter(BankConstants.FILE_NAME, list);
		System.out.println(" Read the Object from a file......");
		FileWriteUtil.fileReader(BankConstants.FILE_NAME);
	}

}
