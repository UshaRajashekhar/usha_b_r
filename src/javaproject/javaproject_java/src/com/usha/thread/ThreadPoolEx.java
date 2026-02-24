package com.usha.thread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


public class ThreadPoolEx {

	public static void main(String[] args) {

		ExecutorService es=Executors.newFixedThreadPool(5);
		
		try{
			for(int i=0;i<=11;i++) {
		Thread.sleep(1000);
			es.execute(()-> {
				System.out.println(Thread.currentThread().getName()+"executing task");
			});
			}
		}catch(Exception e) {
			
		}
	es.shutdown();
	}

}
