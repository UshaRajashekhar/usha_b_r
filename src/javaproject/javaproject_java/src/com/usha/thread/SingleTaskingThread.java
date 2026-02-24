package com.usha.thread;

public class SingleTaskingThread  implements Runnable{
	String str;
	SingleTaskingThread(String str){
		this.str=str;
		
	}
	@Override
	public void run() {
		for (int i = 0; i < 10; i++) {
			System.out.println("name is "+str+i);

		}
		
	}
	public static void main(String[] args) {
		SingleTaskingThread obj=new SingleTaskingThread("usha");
		//SingleTaskingThread obj1=new SingleTaskingThread("priya");
		Thread t=new Thread(obj);
		//Thread t1=new Thread(obj1);

		t.start();
		//t1.start();
	}
}
