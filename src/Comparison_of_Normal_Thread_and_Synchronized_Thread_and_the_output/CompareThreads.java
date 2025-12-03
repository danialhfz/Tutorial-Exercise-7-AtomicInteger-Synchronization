package Comparison_of_Normal_Thread_and_Synchronized_Thread_and_the_output;

public class CompareThreads {

    public static void main(String[] args) throws InterruptedException {

        int testThreads = 10;

        long normalStart = System.nanoTime();
        Thread[] normal = new Thread[testThreads];
        for (int i = 0; i < testThreads; i++) {
            normal[i] = new NormalThread();
            normal[i].start();
        }
        for (Thread t : normal) {
            t.join();
        }
        long normalEnd = System.nanoTime();
        double normalSeconds = (normalEnd - normalStart) / 1_000_000_000.0;


        long syncStart = System.nanoTime();
        Thread[] sync = new Thread[testThreads];
        for (int i = 0; i < testThreads; i++) {
            sync[i] = new SynchronizedThread();
            sync[i].start();
        }
        for (Thread t : sync) {
            t.join();
        }
        long syncEnd = System.nanoTime();
        double syncSeconds = (syncEnd - syncStart) / 1_000_000_000.0;


        System.out.println("Normal thread = " + normalSeconds + " seconds");
        System.out.println("Synchronized thread = " + syncSeconds + " seconds");
    }
}

class NormalThread extends Thread {
    public void run() {
        for (int i = 0; i < 50000; i++) {
            double x = Math.sqrt(i);
        }
    }
}

class SynchronizedThread extends Thread {

    private static final Object lock = new Object();

    public void run() {
        for (int i = 0; i < 50000; i++) {
            synchronized (lock) {
                double x = Math.sqrt(i);
            }
        }
    }
}