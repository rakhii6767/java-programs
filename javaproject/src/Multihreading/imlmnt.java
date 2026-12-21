package Multihreading;

public class imlmnt implements Runnable {

	public void run() {
		for (int i = 0; i < 10; i++) {
			System.out.println(i);
		}
	}

	public static void main(String[] args) {
		System.out.println("man mehod sared");
		imlmnt i1 = new imlmnt();
		Thread t1 = new Thread(i1);
		t1.start();
		System.out.println("main method ended");

	}

}
