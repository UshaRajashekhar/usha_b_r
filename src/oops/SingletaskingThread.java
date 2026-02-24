package oops;

public class SingletaskingThread implements Runnable {

	public static void main(String[] args) {
		SingletaskingThread s=new SingletaskingThread();
		Thread t=new Thread(s);
		t.start();

	}

	@Override
	public void run() {

		System.out.println("Single tasking Thread");
		display(10,10);
		calculate(20);
		
		
	}

	private void calculate(int a) {

		a=a*10;
		System.out.println("Value of a is ::"+a);
		
		
	}

	private void display(int a,int b) {

		if(a==b) {
			System.out.println("both are equal");

		}else {
			System.out.println("not equal");

		}
		
	}

}
