package DesignDataStructures;

import java.util.LinkedList;

/*
Design and implement a Thread-Safe Blocking Queue with:

enqueue(item): add an item, wait if queue is full.

dequeue(): remove and return an item, wait if queue is empty.

✅ 1) Clarify Requirements
Fixed capacity? → Yes, let’s assume so.

Multiple producers/consumers can block and wait safely.

Must be safe for multiple threads.

Should avoid busy-waiting — use wait() and notifyAll() (or modern Condition objects).

✅ 2) Core Idea
👉 Classic solution:

Use a LinkedList for the queue.

Synchronize enqueue and dequeue with synchronized.

Use wait() to pause threads when:

Queue is full → enqueue must wait.

Queue is empty → dequeue must wait.

Use notifyAll() to wake up waiting threads when state changes.
 */
public class BlockingQueue<T> {

    private final LinkedList<T> queue = new LinkedList<>();
    private final int capacity;

    public BlockingQueue(int capacity) {
        this.capacity = capacity;
    }

    //Add an item, wait if null

    public synchronized void enqueue(T item) throws InterruptedException{
        while(queue.size()==capacity){
            wait();
        }
         queue.addLast(item);
        notifyAll();

    }

    public synchronized T dequeue() throws InterruptedException{
        while(queue.isEmpty()){
            wait();
        }
        T item = queue.removeFirst();
        notifyAll();
        return item;
    }
    public synchronized int size(){
        return queue.size();
    }
}
/*
How to Explain in Interview
🗣️ “This is a classic Producer-Consumer problem.
I use a LinkedList as the queue.
enqueue checks if the queue is full — if so, it waits.
dequeue checks if empty — if so, it waits.
When adding or removing an item, I call notifyAll() to wake up waiting threads.
The synchronized keyword ensures only one thread can modify the queue at a time.”

⏱️ Time Complexity:

enqueue: O(1)

dequeue: O(1)

📦 Space:

Up to capacity elements.

🔒 Thread Safety:

Achieved using Java’s intrinsic monitor (synchronized, wait, notifyAll).

✅ Alternatives:

Use ReentrantLock + Condition for more advanced control.

Or Java’s built-in BlockingQueue (e.g., ArrayBlockingQueue).

✅ Edge Cases
Multiple producers/consumers are correctly woken up.

Handles spurious wakeups because while checks the condition again.

Correctly blocks on full/empty.


 */