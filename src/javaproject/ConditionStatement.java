package javaproject;

public class ConditionStatement {
	
	public static void main(String[] args) {
		
		String qualification="puc";
		if(qualification=="B.E" ||qualification=="B.com" ||qualification=="Bsc" ) {
			System.out.println("you are a Degree Student");
		}else if(qualification=="puc" ||qualification=="diploma") {
				System.out.println("You are a college Student");
			}else if(qualification=="SSLC") {
				System.out.println("You are a school Student");

			}else {
				System.out.println("You are  not a Student");

			}
			
		
		int a=8;
		
		if(a>0) {
			System.out.println("positive");
			if(a%2==0) {
				System.out.println("even");

			}else {
				System.out.println("odd");

			}

			}
			
		}
		}
	
	

		