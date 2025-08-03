package JavaMaster.oops_basic.Threads;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ExecuterExample {
    public static void main(String[] args) throws Exception {
        ExecutorService executer = Executors.newFixedThreadPool(2);

        Callable<Integer> task1 = ()->{
            Thread.sleep(1000);
            return 42;
        };
        Callable<String> task2 =()->"Hello from thread!";
        Future<Integer> result1 =executer.submit(task1);
        Future<String> result2 = executer.submit(task2);

        System.out.println("Result1 : "+result1.get());
        System.out.println("Result2 : "+result2.get());

        executer.shutdown();
    }
}
/*
🧾 Java Multithreading Quick Notes (Must-Know)
✅ 1. Runnable Interface
Represents a task to be run on a thread.

Does not return a result or throw checked exceptions.

java
Copy
Edit
Runnable task = () -> System.out.println("Running...");
new Thread(task).start();
✅ 2. Callable<T> Interface
Like Runnable but returns a result and can throw exceptions.

java
Copy
Edit
Callable<Integer> task = () -> 123;
Future<Integer> future = executor.submit(task);
✅ 3. Thread.sleep(milliseconds)
Pauses current thread for a given time.

Throws InterruptedException.

java
Copy
Edit
Thread.sleep(1000); // 1 second pause
✅ 4. Thread.join()
Makes one thread wait for another to finish.

java
Copy
Edit
Thread t = new Thread(task);
t.start();
t.join(); // main waits for t to finish
✅ 5. Synchronization (synchronized)
Prevents race conditions by allowing only one thread to access a block/method at a time.

java
Copy
Edit
public synchronized void increment() {
    count++;
}
✅ 6. wait() / notify()
Used for communication between threads.

Must be used inside a synchronized block.

java
Copy
Edit
synchronized(obj) {
    obj.wait();   // waits
    obj.notify(); // wakes up one waiting thread
}
✅ 7. ExecutorService (Thread Pool)
Manages and reuses threads efficiently.

Submit Runnable or Callable.

java
Copy
Edit
ExecutorService executor = Executors.newFixedThreadPool(2);
executor.submit(() -> System.out.println("Task"));
executor.shutdown();
✅ 8. Future<T>
Represents the result of an async computation.

Use .get() to retrieve the result (blocks until available).

java
Copy
Edit
Future<Integer> future = executor.submit(() -> 5 * 5);
Integer result = future.get(); // returns 25

 */