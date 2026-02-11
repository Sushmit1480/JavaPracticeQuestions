package executorFramework;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class SceduledExecutorServiceClass {

	public static void main(String[] args) {
		ScheduledExecutorService schedular = Executors.newScheduledThreadPool(2);
		schedular.schedule(() -> System.out.println("Task Executed After 5 second delay!"), 5, TimeUnit.SECONDS);
		schedular.scheduleAtFixedRate(() -> System.out.println("Task Executed After Every 5 second delay!"), 5, 5, TimeUnit.SECONDS);
		schedular.schedule(() -> {
			System.out.println("Intialte ShutDown");
			schedular.shutdown();
		}, 30, TimeUnit.SECONDS);
	}
}
