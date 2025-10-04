package multiThreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class EmailService{
	public static final ExecutorService executor=Executors.newFixedThreadPool(10);
	 public static void sendEmail(String recipient) {
	        executor.execute(() -> {
	            System.out.println("Sending email to " + recipient + " on " + Thread.currentThread().getName());
	            try {
	                // Simulate dummy work (sending an email)
	                Thread.sleep(1000);  // Simulate delay
	            } catch (InterruptedException e) {
	                Thread.currentThread().interrupt();  // Handle interruption
	            }
	            System.out.println("Email sent to " + recipient);
	        });
	    }
	
}
public class multiThreadingExecutor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  for (int i = 1; i <= 25; i++) {
			  EmailService.sendEmail("user" + i + "@gmail.com");  // Send email to 1000 users
	        }
		  EmailService.executor.shutdown();  // Gracefully shut down the executor
	}

}
