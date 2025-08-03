package GPTPractice.Threads;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

//🔐 1. ReentrantLock – Advanced alternative to synchronized
//Gives explicit control over locking/unlocking.
//
//Supports tryLock(), lockInterruptibly(), fairness, etc.
public class Reetrant {
    static ReentrantLock lock = new ReentrantLock();
    static int counter = 0;

    public static void main(String[] args) throws InterruptedException {
        Runnable task = () -> {
            for (int i = 0; i < 10000; i++) {
                lock.lock(); // acquire lock
                try {
                    counter++;
                } finally {
                    lock.unlock(); // always release lock in finally
                }
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("Final counter: " + counter); // ✅ 20000

    }
}
//2. AtomicInteger – Lock-free thread-safe counter
//Used for lock-free concurrency – no blocking, uses CAS (compare-and-swap).

class AtomicCounter {
    static AtomicInteger count = new AtomicInteger(0);

    public static void main(String[] args) throws InterruptedException {
        Runnable task = () -> {
            for (int i = 0; i < 10000; i++) {
                count.incrementAndGet();  // Atomic + thread-safe
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        t1.start(); t2.start();
        t1.join(); t2.join();

        System.out.println("Atomic count: " + count.get()); // ✅ 20000
    }
}

//AtomicInteger provides incrementAndGet(), getAndIncrement(), compareAndSet(), etc.

