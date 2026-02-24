package com.usha.thread;

class Task1 implements Runnable {
	
	@Override
	public void run() {
		System.out.println("task one ");

	}
}

class Task2 implements Runnable {
	@Override
	public void run() {
		int i=10;
		int b=20;
		System.out.println(i+b);
		System.out.println("task two");

	}

}

public class MultiTasking {
	

	public static void main(String[] args) {
		System.out.println(Thread.currentThread().getName());
		Task1 t1=new Task1();
		Task2 t2=new Task2();
		
		Thread th1=new Thread(t1);
		th1.setName("Thread1");
		Thread th2=new Thread(t2);
		th2.setName("Thread 2");
		th1.start();
		th2.start();
		System.out.println(th1.getName());

	}

}
