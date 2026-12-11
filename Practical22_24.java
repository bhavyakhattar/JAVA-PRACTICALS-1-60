
package jdbcpracticals;

import java.util.concurrent.*;

public class Practical22_24 {

    public static void main(String[] args)
            throws InterruptedException {

        ExecutorService executor =
                Executors.newFixedThreadPool(3);

        for (int i = 1; i <= 5; i++) {

            final int taskId = i;

            executor.submit(() -> {

                System.out.println("Task " + taskId
                        + " Executed by "
                        + Thread.currentThread().getName());

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }

                System.out.println("Task " + taskId
                        + " Completed");
            });
        }

        executor.shutdown();

        System.out.println("Executor Shutdown Initiated");

        if (executor.awaitTermination(10, TimeUnit.SECONDS)) {
            System.out.println("All Tasks Completed Successfully");
        } else {
            executor.shutdownNow();
            System.out.println("Executor Forcefully Stopped");
        }
    }
}
