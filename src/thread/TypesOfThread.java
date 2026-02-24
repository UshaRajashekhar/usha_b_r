package thread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class FixedThread extends Thread{
	
	
}
class Tasks extends Thread{
	private int taskno;
	public Tasks(int taskno) {
		this.taskno=taskno;
	}
	public synchronized void run() {
		for(int i=0;i<=5;i++ ) {
			String name=Thread.currentThread().getName();
			System.out.println(name+"\t"+taskno+"\t"+i);
		}
	}
	
}

public class TypesOfThread {

	public static synchronized void main(String[] args) {
		
		ExecutorService es= Executors.newFixedThreadPool(2);
		Tasks ts[]=new Tasks[3];
		
		for(int i=0;i<3;i++) {
			ts[i]=new Tasks(i);
			es.execute(ts[i]);
			
			
		}
		es.shutdown();
		
	}

}
