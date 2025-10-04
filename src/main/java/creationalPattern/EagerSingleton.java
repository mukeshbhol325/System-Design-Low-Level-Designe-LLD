package creationalPattern;

public class EagerSingleton {

	private static final EagerSingleton instance=new EagerSingleton();
	
	private EagerSingleton() {
		
	}
	
	private static EagerSingleton getInstance() {
		return instance;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println(EagerSingleton.getInstance());
	}

}
