
package jdbcpracticals;

public class Practical10_12 {

    public static void main(String[] args)
            throws InterruptedException {

        Thread t = new Thread(() -> {
            try {
                System.out.println("Thread is Running");

                long end = System.nanoTime() + 500000000L;

                while (System.nanoTime() < end) {
                    // Performing task
                }

                Thread.sleep(2000);

            } catch (InterruptedException e) {
                System.out.println("Thread Interrupted");
            }
        });

        System.out.println("Before Start: " + t.getState());

        t.setPriority(Thread.MAX_PRIORITY);

        System.out.println("Thread Priority: " + t.getPriority());

        t.start();

        System.out.println("After Start: " + t.getState());

        Thread.sleep(1000);

        System.out.println("During Sleep: " + t.getState());

        t.join();

        System.out.println("After Completion: " + t.getState());

        // Daemon Thread

        Thread daemon = new Thread(() -> {
            while (true) {
                try {
                    System.out.println("Daemon Thread Running");
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    break;
                }
            }
        });

        daemon.setDaemon(true);
        daemon.setPriority(Thread.MIN_PRIORITY);

        System.out.println("Is Daemon: " + daemon.isDaemon());
        System.out.println("Daemon Priority: " + daemon.getPriority());

        daemon.start();

        Thread.sleep(1200);

        System.out.println("Main Thread Completed");
    }
}
