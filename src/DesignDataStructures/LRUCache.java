package DesignDataStructures;

import java.util.HashMap;

/*
Design and implement an LRU Cache with:

get(key): return the value if the key exists, else -1.

put(key, value): insert or update. If capacity is full, evict the least recently used key.

Both operations in O(1) time.

✅ 1) Clarify Requirements
Fixed capacity.

If put causes overflow, remove the least recently used item.

get makes that key the most recently used.

Both must be O(1) → no linear scans!

✅ 2) Core Idea
👉 Combine HashMap + Doubly Linked List:

HashMap: maps key -> Node. O(1) lookup.

Doubly Linked List: keeps keys in order of usage.

Head: Most recently used.

Tail: Least recently used.

On get → move node to head.

On put → add new node at head; if over capacity, remove from tail.
 */
public class LRUCache {


    private class Node{
        int key, value;
        Node prev, next;
        Node(int k, int v){
            key=k;
            value=v;
        }
    }

    private final int capacity ;
    private HashMap<Integer, Node>map;
    private Node head, tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        map=new HashMap<>();
        head= new Node(0,0);
        tail = new Node(0,0);
        head.next =tail;
        tail.prev = head;
    }

    public int get(int key){
        if(!map.containsKey(key)){
            return -1;
        }
        Node node = map.get(key);
        remove(node);
        insertToHead(node);
        return node.value;
    }

    public void put(int key, int value){
        if(map.containsKey(key)){
            Node node =map.get(key);
            node.value= value;
            remove(node);
            insertToHead(node);
        }else{
            if(map.size()== capacity){
                Node lru = tail.prev;
                remove(lru);
                map.remove(lru.key);
            }
            Node newNode = new Node(key, value);
            insertToHead(newNode);
            map.put(key,newNode);
        }
    }
    //Remove Node from List
    private void remove(Node node){
        node.prev.next =node.next;
        node.next.prev = node.prev;
    }

    //Insert Node right after head;
    private void insertToHead(Node node){
        node.next =head.next;
        node.prev=head;

        head.next.prev =node;
        head.next = node;
    }
}
/*
To get O(1) for get and put, I combine a HashMap with a Doubly Linked List.
The map gives O(1) access to nodes.
The linked list keeps the usage order.
When I get a key, I move it to the head (most recent).
When I put, I insert at head. If capacity is full, I remove the tail’s previous node (the least recently used).
Dummy head/tail nodes make insert/remove clean.”

⏱️ Time Complexity:

get: O(1)

put: O(1)

📦 Space:

O(capacity)

✅ Edge Cases
put on existing key just updates and moves it to head.

get on missing key returns -1.

Dummy nodes avoid null checks.

✅ Why companies love this question:

Tests if you know how to blend data structures for constant time.

Checks HashMap + DLL pattern → reusable for LFU too.
 */