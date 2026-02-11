package multithreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadPoolExample {

	public static void main(String[] args) {
		long startTime = System.currentTimeMillis();
		ExecutorService executorService = Executors.newFixedThreadPool(3);
		for(int i = 1; i < 10; i++) {
			int finalI = i;
			executorService.submit(() -> {
				long result = factorial(finalI);
				System.out.println(result);
			});
		}
		executorService.shutdown();
		long endTime = System.currentTimeMillis();
		System.out.println("Total time: " + (endTime - startTime));
	}
	
	private static long factorial(int n) {
		try {
			Thread.sleep(1000);
		}catch(InterruptedException e) {
			throw new RuntimeException(e);
		}
		
		long result = 1;
		for(int i = 1; i <= n; i++) {
			result *= i;
		}
		return result;
	}

}
