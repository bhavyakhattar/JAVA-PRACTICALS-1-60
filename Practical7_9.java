
package jdbcpracticals;

public class Practical7_9 {

    public static void main(String[] args)
            throws InterruptedException {

        Thread t1 = new Thread(() -> {
            try {
                for (int i = 1; i <= 3; i++) {
                    System.out.println("Thread 1: " + i);
                    Thread.sleep(500);
                }

                System.out.println("Thread 1 Completed");

            } catch (InterruptedException e) {
                System.out.println("Thread 1 Interrupted");
            }
        });

        Thread t2 = new Thread(() -> {
            System.out.println("Thread 2 Started");
            System.out.println("Thread 2 Completed");
        });

        Thread t3 = new Thread(() -> {
            try {
                System.out.println("Thread 3 Going to Sleep");
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                System.out.println("Thread 3 Interrupted!");
            }
        });

        t1.start();

        System.out.println("Waiting for Thread 1 using join()");
        t1.join();

        t2.start();
        t2.join();

        t3.start();

        Thread.sleep(1000);

        System.out.println("Interrupting Thread 3");
        t3.interrupt();
        t3.join();

        System.out.println("All Threads Completed");
    }
}
