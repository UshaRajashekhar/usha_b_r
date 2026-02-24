package oops;

class Class1 extends Thread {
	public void run() {
		System.out.println("Run method inside Class1");
	}
}

class Class2 extends Thread {
	public void run() {
		System.out.println("Run method inside Class2");
	}
}

public class ThreadGroupEX {
	public static void main(String[] args) {
		Class1 c1 = new Class1();
		Class2 c2 = new Class2();
		ThreadGroup tg1 = new ThreadGroup("Group1");
		ThreadGroup tg2 = new ThreadGroup("Group2");
		Thread t1 = new Thread(tg1, c1, "thread-1");
		Thread t2 = new Thread(tg1, c2, "thread-2");
		Thread t3 = new Thread(tg2, c1, "thread-3");
		Thread t4 = new Thread(tg2, c2, "thread-4");
		t1.start();
		t2.start();
		t3.start();
		t4.start();
		System.out.println(t2.getThreadGroup());
		System.out.println(t4.getThreadGroup());

		System.out.println("group 1 Active count is "+tg1.activeCount());
		System.out.println("group 2 Active count is "+tg2.activeCount());
		System.out.println(tg1.activeGroupCount());

	}

}
