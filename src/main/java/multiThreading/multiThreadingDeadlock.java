package multiThreading;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.TimeUnit;

// ─────────────────────────────────────────────
// Deadlock Prevention using tryLock() with timeout
// ─────────────────────────────────────────────
class TryLockWithTimeout {

    static class Resource {
        final int id;
        final ReentrantLock lock = new ReentrantLock();

        public Resource(int id) {
            this.id = id;
        }
    }

    public static void main(String[] args) {

        // Create two shared resources
        Resource r1 = new Resource(1);
        Resource r2 = new Resource(2);

        // Thread 1: tries to lock r1 then r2
        Runnable task1 = () -> tryTransfer(r1, r2);

        // Thread 2: tries to lock r2 then r1 (reverse order)
        Runnable task2 = () -> tryTransfer(r2, r1);

        new Thread(task1, "T1").start();
        new Thread(task2, "T2").start();
    }

    public static void tryTransfer(Resource a, Resource b) {
        boolean acquiredA = false;
        boolean acquiredB = false;

        try {
            // Try locking first resource with timeout
            acquiredA = a.lock.tryLock(100, TimeUnit.MILLISECONDS);
            if (acquiredA) {
                System.out.println(Thread.currentThread().getName() + " locked Resource " + a.id);

                // Simulate some work
                Thread.sleep(50);

                // Try locking second resource with timeout
                acquiredB = b.lock.tryLock(100, TimeUnit.MILLISECONDS);
                if (acquiredB) {
                    System.out.println(Thread.currentThread().getName() + " locked Resource " + b.id);
                    System.out.println("Transfer successful between " + a.id + " and " + b.id);
                } else {
                    System.out.println(Thread.currentThread().getName() + " could not lock Resource " + b.id + " - backing off");
                }
            } else {
                System.out.println(Thread.currentThread().getName() + " could not lock Resource " + a.id + " - backing off");
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            // Always release acquired locks
            if (acquiredB) b.lock.unlock();
            if (acquiredA) a.lock.unlock();
        }
    }
}

