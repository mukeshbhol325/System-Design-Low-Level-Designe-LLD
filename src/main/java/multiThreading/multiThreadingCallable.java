package multiThreading;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

// Callable task to calculate ETA
class ETACalculationTask implements Callable<String> {
    @Override
    public String call() throws Exception {
        Thread.sleep(5000); // Simulate delay
        System.out.println("ETA calculated using Callable.");
        return "ETA: 25 minutes";
    }
}

// Runnable task to send SMS
class SMSTaskk implements Runnable {
    @Override
    public void run() {
        try {
            Thread.sleep(2000); // Simulate delay
            System.out.println("SMS Sent using Runnable.");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

// Runnable task to send Email
class EmailTaskk implements Runnable {
    @Override
    public void run() {
        try {
            Thread.sleep(3000); // Simulate delay
            System.out.println("Email Sent using Runnable.");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

// Main class
public class multiThreadingCallable {

    public static void main(String[] args) {
        // Create FutureTask for ETA calculation
        FutureTask<String> etaTask = new FutureTask<>(new ETACalculationTask());

        // Create threads
        Thread etaThread = new Thread(etaTask);
        Thread smsThread = new Thread(new SMSTaskk());
        Thread emailThread = new Thread(new EmailTaskk());

        System.out.println("Tasks Started.\n");

        // Start threads
        etaThread.start();
        System.out.println("Task 1 (ETA) ongoing...");

        smsThread.start();
        System.out.println("Task 2 (SMS) ongoing...");

        emailThread.start();
        System.out.println("Task 3 (Email) ongoing...");

        try {
            // Get result from FutureTask (blocks until ETA is done)
            System.out.println(etaTask.get());

            // Wait for SMS and Email threads to finish
            smsThread.join();
            emailThread.join();
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("All tasks completed.");
    }
}
