package oops;

public class ThreadsClass {

	public static void main(String[] args) {
		// ThreadsClass thread=new ThreadsClass();
		Thread t = Thread.currentThread();
		System.out.println(t.getName());
		System.out.println(t);

		//t.start();
	}

}
