package practice;

public class ForLoop {

	public static void main(String[] args) {

		for(int i=5;i>=1;i--) {
			for(int j=1;j<=i;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
		System.out.println("============================");
		
		int n=5;
		for(int l=0;l<=n;l++) {
			for(int k=0;k<=n;k++) {
				if(l==5||k==0||k==5) {
					System.out.print("*");
					
				}else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
		
		/*
		 * * * *
		 *     *
		 * * * *
		 * 
		 * 
		*/
		System.out.println("============================");

		
		for(int p=0;p<=5;p++) {
			for(int s=0;s<=5;s++) {
				if(p==0||p==(5+1)/2||s==0||s==5&&s==(5+1)/2) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
				
			}
			System.out.println();
			
		}
		
		System.out.println("================================");
		
		for(int s=0;s<=6;s++) {
			for(int r=0;r<=6;r++) {
				if(s==r||s+r==6||s==3||r==3) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
			}
			System.out.println();
			
		}
		System.out.println("================================");
		
		

		
	}

}
