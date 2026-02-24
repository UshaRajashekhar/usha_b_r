package thread;



public class TThread implements Runnable{

	public static void main(String[] args) {
		TThread ts=new TThread();
		Thread t=new Thread(ts);
		t.setName("First_Thread");
		t.setPriority(6);
		System.out.println(t.getName() + t.getPriority());
		System.out.println(Thread.currentThread());
		t.start();
	
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		
	}

	

}
