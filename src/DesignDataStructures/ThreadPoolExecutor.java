package DesignDataStructures;
/*
Design and implement a Thread Pool Executor:

Submit tasks (Runnable) to be executed.

Maintain a fixed pool of worker threads.

Idle workers wait for tasks.

When tasks arrive, idle workers pick them up.

If no workers are free, tasks wait in a queue.

✅ 1) Clarify Requirements
Fixed number of worker threads.

Tasks are Runnable.

Tasks are executed in FIFO order.

Threads should block and wait for new tasks if the queue is empty.

Safe for multiple producers submitting tasks.

Graceful shutdown is optional (we can mention it).

✅ 2) Core Idea
👉 Combine:

A Blocking Queue for tasks.

A fixed number of Worker threads.

Each Worker loops: take a task from queue → run it → repeat.

submit just adds tasks to the queue.
 */
import java.util.LinkedList;
import java.util.List;

public class ThreadPoolExecutor {
    private final BlockingQueue<Runnable> taskQueue;
    private final List<Worker> workers;

    public ThreadPoolExecutor(int numThreads, int queueCapacity) {
        taskQueue = new BlockingQueue<>(queueCapacity);
        workers = new LinkedList<>();

        for (int i = 0; i < numThreads; i++) {
            Worker worker = new Worker();
            workers.add(worker);
            worker.start();
        }
    }

    // Submit a task
    public void submit(Runnable task) throws InterruptedException {
        taskQueue.enqueue(task);
    }

    // Simple Worker thread
    private class Worker extends Thread {
        public void run() {
            try {
                while (true) {
                    Runnable task = taskQueue.dequeue();
                    task.run();
                }
            } catch (InterruptedException e) {
                // Thread interrupted, can exit gracefully
                Thread.currentThread().interrupt();
            }
        }
    }

    // Basic Blocking Queue (reusing previous implementation)
    private static class BlockingQueue<T> {
        private final LinkedList<T> queue = new LinkedList<>();
        private final int capacity;

        public BlockingQueue(int capacity) {
            this.capacity = capacity;
        }

        public synchronized void enqueue(T item) throws InterruptedException {
            while (queue.size() == capacity) {
                wait();
            }
            queue.addLast(item);
            notifyAll();
        }

        public synchronized T dequeue() throws InterruptedException {
            while (queue.isEmpty()) {
                wait();
            }
            T item = queue.removeFirst();
            notifyAll();
            return item;
        }
    }
}

/*
This is a basic thread pool:
I maintain a Blocking Queue for tasks.
I start n Worker threads at construction.
Each Worker loops forever: it blocks on dequeue if there’s no work, and runs the task if there is one.
The submit method puts tasks into the queue.
The queue’s blocking behavior naturally handles backpressure — if the queue is full, the producer waits.”

⏱️ Time Complexity:

submit: O(1) + blocking if full

Worker runs tasks sequentially

📦 Space:

O(M) for M queued tasks.

🔒 Thread Safety:

The Blocking Queue handles concurrency.

Workers only pull from the queue.

✅ Edge Cases

Tasks queue up if all threads are busy.

Idle threads block on empty queue.

No explicit shutdown() here, but adding an interrupt() method to stop workers is straightforward.

✅ Production Note

Java’s real ThreadPoolExecutor is more robust:

Core vs max threads.

Idle timeout.

Task rejection policy.

Advanced scheduling.
 */