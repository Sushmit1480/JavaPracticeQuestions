package multithreading;

public class Test {

	public static void main(String[] args) {
		World world = new World();
		world.start();
		
		WorldRunnable runnable = new WorldRunnable();
		Thread t1 = new Thread(runnable);
		
		t1.start();
		
		for(int i = 0; i < 100000; i++) {
			System.out.println(Thread.currentThread().getName());
		}
	}

}
