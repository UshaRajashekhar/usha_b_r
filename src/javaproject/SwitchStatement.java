package javaproject;

import java.util.Scanner;

public class SwitchStatement {

	public static void main(String[] args) {

		String day="friday";
		switch (day) {
		case "Sunday":
			System.out.println("Today is "+day+ " enjoy holiday");
			break;
			
		case "monday":
		case "tuesday":
		case "wednesday":
		case "thursday":
		case "friday":
		case "saturday":
			System.out.println("Today is "+day+" get off to work");
			break;
			default:
				System.out.println("error");
				break;
			
		}
		
		int age=20;
		switch(age) {
		case 18:
			System.out.println("adult " +age);
			break;
		case 20:
			System.out.println("teen ager " +age);
			break;
			default:
				System.out.println("error");
				break;
				
				


			
		}
		
		
		
		
	}

}
