package creationalPattern;

public class LazySingletonInstance {

	public static LazySingletonInstance instance;
	
	private LazySingletonInstance() {
		
	}
	
	public static LazySingletonInstance getInstance() {
		if(instance==null) {
			instance=new LazySingletonInstance();
		}
		return instance;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println(LazySingletonInstance.getInstance());
	}

}
