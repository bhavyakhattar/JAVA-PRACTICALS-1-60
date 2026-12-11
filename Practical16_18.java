
package jdbcpracticals;

public class Practical16_18 {

    static class SharedTasks {

        int count1 = 0;
        int count2 = 0;

        Object lock1 = new Object();
        Object lock2 = new Object();

        // Synchronized Methods

        synchronized void method1() {
            count1++;
        }

        synchronized void method2() {
            count2++;
        }

        // Synchronized Blocks

        void task1() {
            synchronized (lock1) {
                count1++;
            }
        }

        void task2() {
            synchronized (lock2) {
                count2++;
            }
        }
    }

    public static void main(String[] args)
            throws InterruptedException {

        SharedTasks obj = new SharedTasks();

        long start = System.nanoTime();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 100000; i++) {
                obj.method1();
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 100000; i++) {
                obj.method2();
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Synchronized Methods:");
        System.out.println("Count 1: " + obj.count1);
        System.out.println("Count 2: " + obj.count2);

        System.out.println("Time: " +
            (System.nanoTime() - start) / 1000000.0 + " ms");

        obj.count1 = 0;
        obj.count2 = 0;

        start = System.nanoTime();

        Thread t3 = new Thread(() -> {
            for (int i = 0; i < 100000; i++) {
                obj.task1();
            }
        });

        Thread t4 = new Thread(() -> {
            for (int i = 0; i < 100000; i++) {
                obj.task2();
            }
        });

        t3.start();
        t4.start();

        t3.join();
        t4.join();

        System.out.println("\nSynchronized Blocks:");
        System.out.println("Count 1: " + obj.count1);
        System.out.println("Count 2: " + obj.count2);

        System.out.println("Time: " +
            (System.nanoTime() - start) / 1000000.0 + " ms");
    }
}
