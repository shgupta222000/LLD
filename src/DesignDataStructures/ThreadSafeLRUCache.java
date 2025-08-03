package DesignDataStructures;

import java.util.HashMap;

/*
Design an LRU Cache that is thread-safe:

Same as classic LRU (get and put are O(1))

Must support multiple threads safely — no race conditions, no inconsistent state.

✅ 1) Clarify Requirements
Multiple threads can call get or put concurrently.

Must avoid data races (e.g., two threads modifying the list at once).

Needs mutual exclusion around critical operations.

Same LRU behavior as before: get makes a node most recent, put may evict LRU.

✅ 2) Core Idea
👉 Same HashMap + Doubly Linked List, but with thread safety:

Wrap critical sections (get and put) with a lock.

Use synchronized blocks or ReentrantLock.

For high concurrency, advanced solutions use ConcurrentHashMap + ConcurrentLinkedDeque — but that’s more complex and sometimes unnecessary.
 */
public class ThreadSafeLRUCache {


    private class Node{
        int key, value;
        Node prev, next;

        Node( int k , int v){
            key=k;
            value=v;
        }
    }


    private final int capacity;
    private final HashMap<Integer, Node> map;
    private final Node head, tail;

    public ThreadSafeLRUCache(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>();

        head = new Node(0, 0); // dummy head
        tail = new Node(0, 0); // dummy tail
        head.next = tail;
        tail.prev = head;
    }

    public synchronized int get(int key) {
        if (!map.containsKey(key)) {
            return -1;
        }

        Node node = map.get(key);
        remove(node);
        insertToHead(node);
        return node.value;
    }

    public synchronized void put(int key, int value) {
        if (map.containsKey(key)) {
            Node node = map.get(key);
            node.value = value;
            remove(node);
            insertToHead(node);
        } else {
            if (map.size() == capacity) {
                Node lru = tail.prev;
                remove(lru);
                map.remove(lru.key);
            }

            Node newNode = new Node(key, value);
            insertToHead(newNode);
            map.put(key, newNode);
        }
    }

    private void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void insertToHead(Node node) {
        node.next = head.next;
        node.prev = head;

        head.next.prev = node;
        head.next = node;
    }
}
/*
The thread-safe LRU is the same HashMap + Doubly Linked List idea, but I wrap get and put in synchronized so only one thread can modify or read the internal state at a time.
This prevents race conditions — e.g., one thread removing while another inserts.
For production-grade concurrency with high throughput, I’d look at fine-grained locks or ReadWriteLock, but synchronized covers correctness.”

⏱️ Time Complexity:

get: O(1)

put: O(1)

📦 Space:

O(capacity)

🔒 Thread Safety:

synchronized ensures atomic operations.

No two threads can interleave operations on the internal data structures.

✅ Alternatives
ReentrantLock for more control.

ConcurrentHashMap + ConcurrentLinkedDeque for lock splitting — more advanced.

✅ Key Takeaway:
Thread-safety is about correctness first.
Performance optimizations come later if profiling shows contention bottlenecks.
 */