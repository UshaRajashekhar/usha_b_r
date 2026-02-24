package thread;

import java.io.IOException;

public class Terminating1 implements Runnable{
	boolean terminate=false;
	
	@Override
	public void run() {
		int i=2;
		try {
		for(int j=0;j<=10;j++) {
			Thread.sleep(1000);
			System.out.println(i+"*"+j+"= "+i*j);
			if(terminate)return;
		}
		}catch(Exception e) {
			
		}
		
	}
	public static void main(String[] args) throws IOException {
		Terminating1 tr= new Terminating1();
		Thread t=new Thread(tr);
		t.start();
		System.in.read();
		tr.terminate=true;
	}

	
}

