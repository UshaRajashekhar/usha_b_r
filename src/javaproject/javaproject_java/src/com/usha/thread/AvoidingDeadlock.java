package com.usha.thread;
class Roomone implements Runnable{
	String roomA=" key1";
	String roomB=" key2";
	@Override
	public void run() {
		synchronized (roomA) {
			System.out.println("RoomA  needs key2");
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
class Room2 extends Roomone implements Runnable{
@Override
public void run() {
	synchronized (roomA) {
		System.out.println("RoomA needs key 1");
		try {
			Thread.sleep(500);
		} catch (Exception e) {
		}
	}
	synchronized (roomB) {
		System.out.println("RoomB needs key2");
	}
}
	}
public class AvoidingDeadlock {
	public static void main(String[] args) {
		Roomone roomA =new Roomone();
		Room2 roomB =new Room2();
		Thread t=new Thread(roomA);
		Thread t1=new Thread(roomB);
		t.start();
		t1.start();
	}
}
