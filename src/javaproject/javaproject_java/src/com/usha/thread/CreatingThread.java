package com.usha.thread;

public class CreatingThread extends Thread {
public void run() {
	for(int i=0;i<=10;i++) {
		System.out.println("thread is running "+i);//single tasking thread
	}
}
	public static void main(String[] args) {
		CreatingThread ct=new CreatingThread();
		Thread t=new  Thread(ct);
		t.start();
		
	}

}
