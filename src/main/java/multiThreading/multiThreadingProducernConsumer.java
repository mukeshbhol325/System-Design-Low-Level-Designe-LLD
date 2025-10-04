package multiThreading;

import java.util.LinkedList;
import java.util.Queue;


import java.util.Random;


import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;

// Represents a code submission by a user
class Submission {
    private static int idCounter = 1; // Used to generate unique submission IDs
    private final int submissionId;
    private final String userName;

    public Submission(String userName) {
        this.userName = userName;
        this.submissionId = idCounter++; // Auto-incrementing ID
    }

    public int getSubmissionId() {
        return submissionId;
    }

    public String getUserName() {
        return userName;
    }
}

// Shared resource between producers (users) and consumers (judges)
class SubmissionQueue {
    private final Queue<Submission> queue = new LinkedList<>(); // Shared buffer
    private final int MAX_CAPACITY = 5; // Bounded buffer size

    // Producer logic: User submits a solution
    public synchronized void submit(Submission submission) throws InterruptedException {
        while (queue.size() == MAX_CAPACITY) {
            System.out.println("⏳ Queue full. " + submission.getUserName() + " is waiting to submit.");
            wait(); // Releases lock and waits for space
        }

        queue.offer(submission);
        System.out.println(submission.getUserName() + " submitted code: #" + submission.getSubmissionId());

        notifyAll(); // Notifies judges
    }

    // Consumer logic: Judge processes a submission
    public synchronized Submission consume(String judgeName) throws InterruptedException {
        while (queue.isEmpty()) {
            System.out.println("△ " + judgeName + " waiting for submissions...");
            wait(); // Releases lock and waits for submissions
        }

        Submission sub = queue.poll();
        System.out.println("⚙️ " + judgeName + " started evaluating submission #" +
                           sub.getSubmissionId() + " from " + sub.getUserName());

        notifyAll(); // Notifies waiting producers
        return sub;
    }
}

// Producer thread → represents a User submitting solutions
class User extends Thread {
    private final SubmissionQueue submissionQueue;
    private final String userName;
    private final Random random = new Random();

    public User(String userName, SubmissionQueue submissionQueue) {
        this.userName = userName;
        this.submissionQueue = submissionQueue;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Submission sub = new Submission(userName);
                submissionQueue.submit(sub);

                // Simulate time between submissions
                Thread.sleep(1000 + random.nextInt(2000));
            }
        } catch (InterruptedException e) {
            System.out.println(userName + " stopped submitting.");
        }
    }
}

// Consumer thread → represents a Judge evaluating submissions
class Judge extends Thread {
    private final SubmissionQueue submissionQueue;
    private final String judgeName;
    private final Random random = new Random();

    public Judge(String judgeName, SubmissionQueue submissionQueue) {
        this.judgeName = judgeName;
        this.submissionQueue = submissionQueue;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Submission sub = submissionQueue.consume(judgeName);

                // Simulate evaluation time
                Thread.sleep(1500 + random.nextInt(2000));

                System.out.println("✅ " + judgeName + " finished evaluating submission #" +
                                   sub.getSubmissionId() + " from " + sub.getUserName());
            }
        } catch (InterruptedException e) {
            System.out.println(judgeName + " stopped evaluating.");
        }
    }
}

// Main Driver
public class multiThreadingProducernConsumer {
    public static void main(String[] args) {
        SubmissionQueue submissionQueue = new SubmissionQueue();

        // Create Users (Producers)
        User user1 = new User("Alice", submissionQueue);
        User user2 = new User("Bob", submissionQueue);
        User user3 = new User("Charlie", submissionQueue);

        // Create Judges (Consumers)
        Judge judge1 = new Judge("Judge-1", submissionQueue);
        Judge judge2 = new Judge("Judge-2", submissionQueue);

        // Start threads
        user1.start();
        user2.start();
        user3.start();
        judge1.start();
        judge2.start();
    }
}
