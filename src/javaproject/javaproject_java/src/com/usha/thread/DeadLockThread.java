package com.usha.thread;
class RoomA implements Runnable{
	String roomA=" key1";
	String roomB=" key2";
	

	@Override
	public void run() {
		synchronized (roomA) {
			System.out.println("Room a needs key2");
			try {
				Thread.sleep(1000);
			}catch (Exception e) {
			}
		}
		synchronized (roomB) {
			System.out.println("roomB needs key1 ");
		}
		
	}
	
}
class RoomB extends RoomA implements Runnable{
@Override
public void run() {
	synchronized (roomB) {
		System.out.println("RoomB needs key 1");
		try {
			Thread.sleep(500);
		} catch (Exception e) {
		}
	}
	synchronized (roomA) {
		System.out.println("RoomA needs key2");
		
	}
}
	
	}
	


public class DeadLockThread {
		public static void main(String[] args) {
				RoomA roomA =new RoomA();
				RoomB roomB =new RoomB();
				Thread t=new Thread(roomA);
				Thread t1=new Thread(roomB);
				t.start();
				t1.start();


	}

}
