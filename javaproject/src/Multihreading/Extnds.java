package Multihreading;

public class Extnds extends Thread{

	public void run() {
		for (int i = 0; i < 10; i++) {
			System.out.println(i);
		}
	}

	public static void main(String[] args) {
		System.out.println("main mehod started");
		Extnds  a1 = new Extnds ();
		 a1.start();
		for (int i = 0; i <= 10; i++) {
			System.out.println(i);
		}
		System.out.println("main mehod ended");
	}

}
