package com.usha.thread;
class One  implements Runnable{
	String name;
	@Override
	public void run() {
		for(int i=0;i<=5;i++) {
			System.out.println(name+i);
		}
	}
}
class Two implements Runnable{
	@Override
	
	public synchronized void run() {
		for(int i=0;i<=10;i++) {
			System.out.println("Multi-tasking thread Two::"+i);
		}
	}
}
public class Multitaskingthread {
	public static void main(String[] args) {
		One one=new One();
		Two two=new Two();
		one.name="multi-task";
		Thread t=new Thread(one);
		Thread th=new Thread(two);
		t.start();
		th.start();
	}

}
