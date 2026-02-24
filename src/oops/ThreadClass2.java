package oops;

class Intrrupt implements Runnable{

	@Override
	public void run() {
		try {
			Thread.sleep(100);
			for(int i=0;i<=5;i++) {
				System.out.println(i);
			}
		}catch(Exception e) {
			System.out.println("thread is interrupted");
		}

		
		

		
	}
	
}

class Int extends Thread{
	public void run() {
		int i=20;
		try {
			Thread.sleep(2000);
			if(i>=18) {
				System.out.println("eligble for vote");
			}
		}catch(InterruptedException e) {
			System.out.println("Interrupted");
		}
	}
}

public class ThreadClass2 {

	public static void main(String[] args) {
		Intrrupt i=new Intrrupt();
		Int i1=new Int();
		Thread t=new Thread(i1);
		t.start();
		
		try {
			Thread.sleep(3000);
		}catch(Exception e) {
			System.out.println("Method Interrupted");
			e.printStackTrace();
		}
		
		t.interrupt();
	}

}
