package com.usha.core.java.projects;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.Scanner;

import com.usha.core.java.projects.constats.BankConstants;

public class BankDetails extends UserDetails {
	public BankDetails(String name, int age, double balance, double wdamount) {
		super(name, age, balance, wdamount);
		// TODO Auto-generated constructor stub
	}

	static {
		double balance = BankConstants.BALANCE;

		Scanner sc = new Scanner(System.in);
		System.out.println("Please choose the below options");
		System.out.println("1:Check your balance");
		System.out.println("2:add amount");
		System.out.println("3:withdraw amount");

		int options = sc.nextInt();
		switch (options) {
		case 1:
			System.out.println("Balance is :" + balance);
			break;
		case 2:
			System.out.println("Add Amount ");
			double amount = sc.nextDouble();
			balance += amount;
			System.out.println("Total Amount is" + balance);
			break;
		case 3:
			System.out.println("Enter Withdraw Amount ");
			double withdraw = sc.nextInt();
			 balance -=  withdraw;//sc.nextInt();
			System.out.println("Remaining Balance is" + balance);
		default:
			System.out.println("Please Enter  Above Option's 1,2,3 Only");

			break;

		}

		try (BufferedWriter bw = new BufferedWriter(new FileWriter(BankConstants.FILE_NAME))) {

		} catch (Exception e) {

		}

	}

}
