package thread;

public class ThreadHook extends Thread {
	public void run() {
		System.out.println("Shutdown hook");
	}
	

	public static void main(String[] args) {

		Runtime r=Runtime.getRuntime();
		r.addShutdownHook(new ThreadHook());
		System.out.println("Main method");
			}

}
