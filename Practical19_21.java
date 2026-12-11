
package jdbcpracticals;

import java.util.LinkedList;
import java.util.Queue;

public class Practical19_21 {

    static class Buffer {

        Queue<Integer> queue = new LinkedList<>();
        int capacity = 3;

        synchronized void produce(int item)
                throws InterruptedException {

            while (queue.size() == capacity) {
                System.out.println("Buffer Full! Producer Waiting");
                wait();
            }

            queue.add(item);

            System.out.println("Produced: " + item
                    + " | Buffer: " + queue);

            notifyAll();
        }

        synchronized void consume()
                throws InterruptedException {

            while (queue.isEmpty()) {
                System.out.println("Buffer Empty! Consumer Waiting");
                wait();
            }

            int item = queue.remove();

            System.out.println("Consumed: " + item
                    + " | Buffer: " + queue);

            notify();
        }
    }

    public static void main(String[] args)
            throws InterruptedException {

        Buffer b = new Buffer();

        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 10; i++) {
                    b.produce(i);
                    Thread.sleep(100);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 10; i++) {
                    b.consume();
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        consumer.start();

        Thread.sleep(300);

        producer.start();

        producer.join();
        consumer.join();

        System.out.println("Production and Consumption Completed");
    }
}
