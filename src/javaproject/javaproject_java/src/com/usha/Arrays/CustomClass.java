package com.usha.Arrays;

import java.util.Scanner;

class  BankDetials{
	String username;
	String bname;
	long acno;
	public BankDetials(String username, String bname, long acno) {
		super();
		this.username = username;
		this.bname = bname;
		this.acno = acno;
	}
	public String getUsername() {
		return username;
	}
	public String getBname() {
		return bname;
	}
	public long getAcno() {
		return acno;
	}
	@Override
	public String toString() {
		return "BankDetials [username=" + username + ", bname=" + bname + ", acno=" + acno + "]";
	}
	
}
public class CustomClass {
	public static void main(String[] args) {
		BankDetials banks[]=new BankDetials[2];
		//banks[0]= new BankDetials("","",4);
		Scanner sc=new Scanner(System.in);
		
		String userName=null;
		String bankName=null;
		long accNo=0;
		BankDetials bankObj=null;
		
		for(int  i=0;i<2;i++) {
			System.out.println("Enter Username");
			userName=sc.next();
			System.out.println("Enter Bank Name");
			bankName=sc.next();
			System.out.println("Enter Account number");
			accNo=sc.nextLong();
			
			bankObj=new BankDetials(userName, bankName, accNo);
			
			banks[i]=bankObj;// 0,1 
		}
		for(BankDetials bd:banks) {
			System.out.println("UserName::"+bd.getUsername()+"Bank Name::"+bd.getBname()+"AccountNumber ::"+bd.getAcno());
		}
	

	}

}
