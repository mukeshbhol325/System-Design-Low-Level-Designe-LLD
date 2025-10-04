package multiThreading;

class World implements Runnable{
	
	public void run() {
		for(int i=0;i<=200000;i++) {
			System.out.println("Hello World");
			System.out.println(Thread.currentThread().getName());
		}
	}
}

public class EngineeringDigestYoutube01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		World world=new World();
		Thread thread=new Thread(world);
		thread.start();
		

	}

}
