	
			

package Multihreading;

public class Exttndsclasess extends Thread {

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("Main child: " + i);
        }
    }
}

class walk extends Thread {

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("Walking: " + i);
        }
    }
}

class dance extends Thread {

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("Dancing: " + i);
        }
    }
}

class Test {
    public static void main(String[] args) {

        System.out.println("Main method started");

        Exttndsclasess e1 = new Exttndsclasess();
        walk w1 = new walk();
        dance d1 = new dance();

        e1.start();
        w1.start();
        d1.start();

        System.out.println("Main method ended");
    }
}



