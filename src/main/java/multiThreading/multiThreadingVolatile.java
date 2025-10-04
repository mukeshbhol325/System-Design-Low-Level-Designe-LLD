package multiThreading;
class SharedData {
    volatile boolean flag = false;

    public void writer() {
        flag = true;
    }

    public void reader() {
        if (flag) {
            // guaranteed to see true if another thread wrote it
        }
    }
}
/*Volatile is used One thread writes to a variable, and others only read it.*/

public class multiThreadingVolatile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
