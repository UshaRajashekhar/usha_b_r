package com.usha.core.java.project.evotingsystem;

import java.util.Scanner;

public class MainApp {

	public static void main(String[] args) {

		        Scanner sc = new Scanner(System.in);
		        VotingService service = new VotingService();
		        UserClass loggedInUser = null;

		        while (true) {
		            System.out.println("\n===== E-VOTING SYSTEM =====");
		            System.out.println("1. Register");
		            System.out.println("2. Login");
		            System.out.println("3. Vote");
		            System.out.println("4. View Election Result");
		            System.out.println("5. Exit");
		            System.out.print("Choose option: ");

		            int choice = sc.nextInt();
		            sc.nextLine();

		            switch (choice) {
		                case 1:
		                    System.out.print("Enter username: ");
		                    String uname = sc.nextLine();
		                    System.out.print("Enter password: ");
		                    String pwd = sc.nextLine();
		                    service.register(uname, pwd);
		                    break;

		                case 2:
		                    System.out.print("Enter username: ");
		                    uname = sc.nextLine();
		                    System.out.print("Enter password: ");
		                    pwd = sc.nextLine();
		                    loggedInUser = service.login(uname, pwd);
		                    break;

		                case 3:
		                    if (loggedInUser == null) {
		                        System.out.println("Please login first!");
		                    } else {
		                        System.out.println("Candidates:");
		                        service.displayCandidates();
		                        System.out.print("Enter candidate number: ");
		                        int cid = sc.nextInt();
		                        service.vote(loggedInUser, cid);
		                    }
		                    break;

		                case 4:
		                    service.displayResults();
		                    break;

		                case 5:
		                    System.out.println("Thank you for using E-Voting System!");
		                    sc.close();
		                    System.exit(0);

		                default:
		                    System.out.println("Invalid option!");
		            }
		        }
		    }
		

	

}
