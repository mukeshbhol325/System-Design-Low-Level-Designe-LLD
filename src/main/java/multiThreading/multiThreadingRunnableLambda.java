package multiThreading;

public class multiThreadingRunnableLambda {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 // Define Runnable directly as an anonymous class
        Runnable task = new Runnable() {
            @Override
            public void run() {
                try {
                    Thread.sleep(2000); // Simulate delay
                    System.out.println("Task completed using direct Runnable.");
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        };

        // Create and start the thread
        Thread thread = new Thread(task);
        thread.start();
        

                // Define Runnable using a lambda expression
                Runnable taskk = () -> {
                    try {
                        Thread.sleep(2000); // Simulate delay
                        System.out.println("Task completed using Lambda expression.");
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                };

                // Create and start the thread
                Thread threadd = new Thread(taskk);
                threadd.start();
            }
        

	}


