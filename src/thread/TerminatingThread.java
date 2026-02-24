package thread;

import java.io.IOException;

public class TerminatingThread implements Runnable {
	boolean stop = false;
	@Override
	public void run(){
		
			for (int i = 0; i <= 500; i++) {
				try {
					Thread.sleep(100);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
				
				System.out.println("Terminating thread ::" +  i);

				if (stop)
					return;

			}
		
	}

	public static void main(String[] args) throws IOException {
		TerminatingThread th = new TerminatingThread();
		Thread t = new Thread(th);

		t.start();
		System.in.read();
		th.stop = true;
	}

	

}
