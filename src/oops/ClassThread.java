package oops;

public class ClassThread extends Thread {

	public void run() {
		for(int i=0;i<=5;i++) {
			System.out.println(i);
			
		}
		System.out.println("result is");

		display();
		
	}
	public void display() {
		int a=10;
		int b=50;
		int result=a*b;
		System.out.println(result);
	}
	public static void main(String[] args) {

		ClassThread c=new ClassThread();
		c.start();
		
	}

}
