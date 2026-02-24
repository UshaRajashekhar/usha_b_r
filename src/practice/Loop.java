package practice;

public class Loop {
	public static void main(String[] args) {
		int n=6;
		for(int a=0;a<=n;a++) {
			for(int b=0;b<=n;b++) {
				if(b==0||b==n||a==b) {
					System.out.print("*");
				}else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
		System.out.println("----------------------------");

		
		
		
		String day="monday";
		switch(day) {
		case "monday":
		case "tuesday":
		case "wednesday":

			
			System.out.println("its working day");
			break;
		case "sunday":
			System.out.println("its holiday");
break;
default:
	System.out.println("its not day");

		
		
			
		}
	}
	
	
		
	}


