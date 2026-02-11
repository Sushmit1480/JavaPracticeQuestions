package executorFramework;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class WithExecutor {

	public static void main(String[] args) throws InterruptedException {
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
		executorService.awaitTermination(3, TimeUnit.SECONDS);
		long endTime = System.currentTimeMillis();
		System.out.println("Total Time Taken: " + (endTime - startTime));
	}
	
	private static long factorial(int n) {
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		long result = 1;
		for(int i = 1; i <= n; i++) {
			result *= i;
		}
		return result;
	}
}
