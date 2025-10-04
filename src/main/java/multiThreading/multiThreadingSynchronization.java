package multiThreading;


class SafeCounter {
	private final Object lock = new Object();
    private int count = 0;

    // Entire method is protected by the instance’s monitor lock
    public synchronized void increment() {
        count++;          // atomic under the lock
    }
    public  void incrementBlock() {
    	synchronized (lock) {
            count++;
    	}// atomic under the lock
    }

    public synchronized int getCount() {
        return count;
    }
}
public class multiThreadingSynchronization {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
		SafeCounter sf=new SafeCounter();
		Runnable ru=()->{
			for(int i=0;i<10000;i++) {
			sf.increment();
			}
		};
		
		Thread t1=new Thread(ru);
		Thread t2=new Thread(ru);
		t1.start();
		t2.start();
		t1.join();
		t2.join();
		System.out.println(sf.getCount());
		
	}

}
