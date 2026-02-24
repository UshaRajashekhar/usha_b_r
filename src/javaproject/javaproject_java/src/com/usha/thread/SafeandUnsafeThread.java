package com.usha.thread;

class  SafeThread implements  Runnable {
	String  safe="Thread";
	public  void run() {
		synchronized (safe) {
			System.out.println("safe thread");
			
			for(int i=0;i<=20;i++) {
				System.out.println("Safe Thread is executing ..."+i);
			}
		}
	}
}
class UnsafeThread implements Runnable{

	@Override
	public void run() {

		for(int i=0;i<25;i++) {
			System.out.println("Un-Safe Thread is Running ::"+i);
		}
	}
	
	
}
public class SafeandUnsafeThread {

	public static void main(String[] args) {
		SafeThread st= new SafeThread();
		UnsafeThread ust= new UnsafeThread();
		Thread t1= new Thread(st);
		Thread t2= new Thread(ust);
		t1.start();
		t2.start();
		
		

	}

}
