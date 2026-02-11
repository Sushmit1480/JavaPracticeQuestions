package multithreading;

// start run sleep join setPriority interrupt yeild setDaemon

public class ThreadMethods extends Thread{
	
//	To provide custom name to thread
//	public ThreadMethods(String name) {
//		super(name);
//	}

	@Override
	public void run() {
//		set priority
//		for(int i = 1; i <=5; i++) {
//			String a = "";
//			for(int j = 0; j < 100000; j++) {
//				a += "a";
//			}
//			System.out.println(Thread.currentThread().getName() + " - Proiority: " + Thread.currentThread().getPriority() + " - Count: "  + i);
//			try {
//				Thread.sleep(100);
//			}catch(Exception e) {
//				
//			}
//		}
		
//		interrupt
//		try {
//			Thread.sleep(1000);
//			System.out.println("Method is running.....");
//		}catch(InterruptedException e) {
//			System.out.println("Thread interrupted: " + e);
//		}
		
		for(int i = 0; i < 5; i++) {
			System.out.println(Thread.currentThread().getName() + " is running");
			Thread.yield();
		}
	}
	
	public static void main(String[] args) throws InterruptedException {
//		ThreadMethods t1 = new ThreadMethods("Sushmit");
//		t1.start();
//		t1.join();
//		System.out.println("Hello");
		
//		set priority
//		ThreadMethods l = new ThreadMethods("Low Priority Thread");
//		ThreadMethods m = new ThreadMethods("Medium Priority Thread");
//		ThreadMethods h = new ThreadMethods("High Priority Thread");
//		
//		l.setPriority(Thread.MIN_PRIORITY);
//		m.setPriority(Thread.NORM_PRIORITY);
//		h.setPriority(Thread.MAX_PRIORITY);
//		
//		l.start();
//		m.start();
//		h.start();
		
		ThreadMethods t1 = new ThreadMethods();
		ThreadMethods t2 = new ThreadMethods();
		t1.start();	
		t2.start();	
		
//		t1.interrupt();
	}

}
