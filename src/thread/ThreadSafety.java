package thread;

import java.util.concurrent.atomic.AtomicInteger;

// Demonstrates thread safety using AtomicInteger
public class ThreadSafety {
    private AtomicInteger count = new AtomicInteger(0);

    public void runDemo() throws InterruptedException {
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) count.incrementAndGet();
        });
        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) count.incrementAndGet();
        });
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("Final count (should be 2000): " + count.get());
    }

    public static void main(String[] args) throws InterruptedException {
        new ThreadSafety().runDemo();
    }
}

