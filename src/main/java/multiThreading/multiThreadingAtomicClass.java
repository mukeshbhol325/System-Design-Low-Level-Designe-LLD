package multiThreading;
//AtomicInteger
//AtomicBoolean
//AtomicLong, AtomicReferenc
//All atomic classes use a technique called Compare-And-Swap (CAS) at the hardware level. 
//This is what makes them lock-free and highly performant.
import java.util.concurrent.atomic.AtomicInteger;

class PurchaseAtomicCounter {

    // A thread-safe integer backed by hardware-level CAS
    private final AtomicInteger likes = new AtomicInteger(0);

    // Atomically add 1 to the like counter
    public void incrementLikes() {
        int prev, next;
        do {
            // Step 1 – read the current value
            prev = likes.get();

            // Step 2 – compute the desired next value
            next = prev + 1;

            // Step 3 – attempt CAS update
            // If another thread has updated in between, retry
        } while (!likes.compareAndSet(prev, next));
    }

    // Read-only accessor
    public int getCount() {
        return likes.get();
    }
}

public class multiThreadingAtomicClass {
    public static void main(String[] args) throws InterruptedException {
        PurchaseAtomicCounter counter = new PurchaseAtomicCounter();

        // Create 10 threads, each incrementing 1000 times
        int numberOfThreads = 10;
        int incrementsPerThread = 1000;

        Thread[] threads = new Thread[numberOfThreads];

        for (int i = 0; i < numberOfThreads; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < incrementsPerThread; j++) {
                    counter.incrementLikes();
                }
            });
            threads[i].start();
        }

        // Wait for all threads to finish
        for (Thread thread : threads) {
            thread.join();
        }

        // Print final count
        System.out.println("Final like count = " + counter.getCount());
        System.out.println("Expected count   = " + (numberOfThreads * incrementsPerThread));
    }
}
