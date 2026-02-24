package thread;

public class DaemonTest extends Thread {
public void run() {
	if(Thread.currentThread().isDaemon()) {
		System.out.println("Thread is daemonThread");
	}else {
		System.out.println("Thread is not daemonThread ");

	}
	
}
	public static void main(String[] args) {
		DaemonTest t1=new DaemonTest();
		DaemonTest t2=new DaemonTest();

		t1.setDaemon(false);
		t2.setDaemon(true);

		t1.start();
		t2.start();
		
	}

}
