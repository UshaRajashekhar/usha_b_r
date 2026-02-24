package com.usha.core.java.projects;

import java.util.Scanner;

public class AtmNoteDisplanseProject {
	

	public static void main(String[] args) {
		int[]noteDenominations= {2000,500,200,100,50,20,10,5,1};
		Scanner sc=new Scanner(System.in);
		System.out.println("Welcome to the ATM note dispenser.");
		System.out.println("enter the amount to withdraw ::");
		int amount =sc.nextInt();
		/*if(amount%10!=0) {
			System.out.println("invalid amount please enter a value that is a multiple of 10.");
			return;
		}
		*/
		System.out.println("\n dispensing notes ");
		for(int note:noteDenominations) {
			if(amount >= note) {
				int numberOfNotes=amount/note;
				amount%=note;
				System.out.println(note+"::"+numberOfNotes);
			}
		}

	}

}
