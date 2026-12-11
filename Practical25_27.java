
package jdbcpracticals;

import java.util.concurrent.*;

public class Practical25_27 {

    public static void main(String[] args)
            throws Exception {

        ExecutorService executor =
                Executors.newFixedThreadPool(3);

        // Callable Task 1: Factorial

        Callable<Integer> factorial = () -> {

            int result = 1;

            for (int i = 1; i <= 5; i++) {
                result = result * i;
            }

            return result;
        };

        // Callable Task 2: Square

        Callable<Integer> square = () -> {
            return 7 * 7;
        };

        // Callable Task 3: Sum

        Callable<Integer> sum = () -> {

            int total = 0;

            for (int i = 1; i <= 10; i++) {
                total += i;
            }

            return total;
        };

        Future<Integer> f1 = executor.submit(factorial);
        Future<Integer> f2 = executor.submit(square);
        Future<Integer> f3 = executor.submit(sum);

        System.out.println("Factorial of 5: " + f1.get());
        System.out.println("Square of 7: " + f2.get());
        System.out.println("Sum of 1 to 10: " + f3.get());

        executor.shutdown();

        // ScheduledExecutorService

        ScheduledExecutorService scheduler =
                Executors.newScheduledThreadPool(1);

        System.out.println("Scheduling Task After 3 Seconds");

        scheduler.schedule(() -> {

            System.out.println("Scheduled Task Executed!");

        }, 3, TimeUnit.SECONDS);

        scheduler.shutdown();

        scheduler.awaitTermination(10, TimeUnit.SECONDS);

        System.out.println("All Tasks Completed");
    }
}
