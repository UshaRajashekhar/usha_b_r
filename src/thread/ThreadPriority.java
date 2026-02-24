package thread;

public class ThreadPriority implements Runnable {
	@Override
	public void run() {
		Thread.currentThread().getName();
		System.out.println("Thread name ::"+Thread.currentThread().getName());
		System.out.println("Thread Priority ::"+Thread.currentThread().getPriority());


	}

	public static void main(String[] args) {
		ThreadPriority tp=new ThreadPriority();
		Thread t=new Thread(tp,"first thread");
		Thread t1=new Thread(tp,"seccond thread");
		Thread t2=new Thread(tp,"third thread");
		t.setPriority(t.MIN_PRIORITY);
		t1.setPriority(t1.NORM_PRIORITY);
		t2.setPriority(t2.MAX_PRIORITY);
		t.start();
		t1.start();
		t2.start();
		
	}

	

}
