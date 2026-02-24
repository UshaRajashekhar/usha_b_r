package com.usha.thread;

import java.io.IOException;

class Terminating extends Thread{
	boolean stop=false;
	public void run() {
		try {
		for(int i=0;i<100;i++) {
			Thread.sleep(1000);
			System.out.println(i);
			if(stop) 
				return;
		}
		}catch(Exception e) {
			
		}
		
		}
	}

public class ThreadTermination {

	public static void main(String[] args) throws IOException {
		Terminating t=new Terminating();
		Thread th=new Thread(t);
		th.start();
		System.in.read();
		t.stop=true;

	}

}
