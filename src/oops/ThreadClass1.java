package oops;

public class ThreadClass1 extends Thread{
	public void run() {
		System.out.println("Extends thread class");
		show();
	}

	private void show() {

		int a=10;
		if(a%2==0) {
			System.out.println("even number"+a);

		}else {
			System.out.println("odd number"+a);

		}
	}

	public static void main(String[] args) {
		ThreadClass1 th=new ThreadClass1();
		//th.start();
		Thread t=new Thread(th);
		t.start();
	}

}
