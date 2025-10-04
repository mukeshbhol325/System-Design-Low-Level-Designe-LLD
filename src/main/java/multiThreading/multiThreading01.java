package multiThreading;

class SMSThread extends Thread{
	public void run() {
		try {
			Thread.sleep(2000);
			System.out.println("SMS Sent using Thread.");
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}

class EmailThread extends Thread {
    public void run() {
        try {
            Thread.sleep(3000); // 3-second delay for Email
            System.out.println("Email Sent using Thread.");
        } catch(InterruptedException e) {
            e.printStackTrace();
        }
    }    
}

class ETACalculationThread extends Thread {
    public void run() {
        try {
            Thread.sleep(5000); // 5-second delay for ETA calculation
            System.out.println("ETA Calculated using Thread. Estimated Time: 25 minutes.");
        } catch(InterruptedException e) {
            e.printStackTrace();
        }
    }    
}

public class multiThreading01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		SMSThread smsThread = new SMSThread();
        EmailThread emailThread = new EmailThread();
        ETACalculationThread etaThread = new ETACalculationThread();
        

        System.out.println("Task Started.\n");

        // Start all threads
        smsThread.start();
        System.out.println("Task 1 ongoing...");
        
        emailThread.start();
        System.out.println("Task 2 ongoing...");
        
        etaThread.start();
        System.out.println("Task 3 ongoing...");

        try {
			smsThread.join();
			emailThread.join();
	        etaThread.join();
	        System.out.println("All tasks completed.");
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        
        

	}

}
