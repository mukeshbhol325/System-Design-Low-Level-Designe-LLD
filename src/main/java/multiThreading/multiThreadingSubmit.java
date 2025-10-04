package multiThreading;

import java.util.concurrent.*;

// Service to send emails
class EmailServicee {
    public static final ExecutorService executor = Executors.newFixedThreadPool(10);

    // Send email using submit (returns a Future)
    public static Future<String> sendEmail(String recipient) {
        return executor.submit(() -> {
            System.out.println("Sending email to " + recipient + " on " + Thread.currentThread().getName());
            try {
                Thread.sleep(1000); // Simulate delay
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            String message = "Email sent to " + recipient;
            System.out.println(message);
            return message;
        });
    }

    // Gracefully shutdown the executor
    public static void shutdown() {
        executor.shutdown();
        try {
            if (!executor.awaitTermination(10, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}

// Main class demonstrating executor.submit() for emails and a separate Future task
public class multiThreadingSubmit {

    public static void main(String[] args) throws Exception {

        // 1️⃣ Submit a Future task returning a number
        Future<Integer> futureTask = EmailService.executor.submit(() -> {
            Thread.sleep(1000);
            return 77;
        });

        System.out.println("Doing other work while Future task runs...");

        // 2️⃣ Submit multiple email tasks using submit()
        Future<String>[] emailFutures = new Future[25];
        for (int i = 0; i < 25; i++) {
            emailFutures[i] = EmailServicee.sendEmail("user" + (i + 1) + "@gmail.com");
        }

        // 3️⃣ Get result from number Future
        Integer result = futureTask.get();
        System.out.println("Future task result: " + result);

        // 4️⃣ Optionally wait for all email tasks to complete
        for (Future<String> emailFuture : emailFutures) {
            emailFuture.get(); // blocks until each email task finishes
        }

        // 5️⃣ Shutdown executor
        EmailServicee.shutdown();

        System.out.println("All tasks completed.");
    }
}
