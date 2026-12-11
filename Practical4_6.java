
package jdbcpracticals;

public class Practical4_6 {

    static class Task1 extends Thread {
        public void run() {
            for (int i = 1; i <= 5; i++) {
                System.out.println(getName() + ": " + i);
            }
        }
    }

    static class Task2 implements Runnable {
        public void run() {
            for (int i = 1; i <= 5; i++) {
                System.out.println(
                    Thread.currentThread().getName() + ": " + i
                );
            }
        }
    }

    public static void main(String[] args) {

        Task1 t1 = new Task1();
        t1.setName("Thread Class");

        Thread t2 = new Thread(new Task2());
        t2.setName("Runnable Thread");

        t1.start();
        t2.start();
    }
}
