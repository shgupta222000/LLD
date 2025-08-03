package DesignDataStructures;
/*
🚩 Question
Design and implement a basic HashMap.
Support:
put(key, value),get(key),remove(key)
-------------------------------------------------------------------------
Clarify Requirements
Key type: Integer? → Let’s assume integer keys for simplicity.

Value type: Integer.

What if key is not present? → get should return -1.

Collisions must be handled.

Use Separate Chaining (linked lists in buckets) — the classic way.
-------------------------------------------------------------------------------------
Core Idea
Use an array of buckets. Each bucket is a linked list of key-value pairs.

Hash function: key % capacity

For put: go to the bucket → if key exists, update → else add new node.

For get: go to the bucket → search linked list.

For remove: same.
 */
public class MyHash {
    private static class Node{
        int key;
        int value;
        Node next;

        public Node(int key, int value){
            this.key=key;
            this.value=value;
        }
    }
    private final int SIZE =1000;
    private Node[] buckets;

    public MyHash(){
        buckets =new Node[SIZE];
    }
    private int hash(int key){
        return key % SIZE;
    }

    public void put(int key, int value){
        int index = hash(key);
        if(buckets[index]==null){
            buckets[index]=new Node(key,value);
            return;
        }
        Node curr = buckets[index];
        Node prev = null;

        while(curr != null){
            if(curr.key==key){
                curr.value=value;
                return;
            }
            prev = curr;
            curr=curr.next;
        }
        //Not found, add new node at end
        prev.next = new Node(key, value);
    }

    public int get(int key){
        int index = hash(key);

        Node curr = buckets[index];
        while(curr!=null){
            if(curr.key==key){
                return curr.value;
            }
            curr = curr.next;
        }
        return -1;//Not found
    }

    public void remove(int key){
        int index = hash(key);

        Node curr = buckets[index];
        Node prev = null;

        while(curr!= null){
            if(curr.key==key){
                if(prev == null){
                    buckets[index]=curr.next;
                }else{
                    prev.next=curr.next;
                }
                return;
            }
            prev = curr;
            curr = curr.next;
        }
    }

}
/*
I implement my own HashMap with Separate Chaining:
Each bucket is a linked list.
The hash function maps keys to a bucket index.
For put, I check if the key exists: if yes, update its value; otherwise, append a new node.
For get, I look up the bucket and walk the list.
For remove, I unlink the node from the linked list.

⏱️ Time Complexity:

Average: O(1) for put, get, remove if well-distributed.

Worst-case: O(n) if all keys collide (bad hash).

📦 Space:

O(N) for storing keys + values + links.

 Edge Cases
Negative keys? → Our hash works fine if mod handles negative input.

Load factor? → A production-grade map resizes to avoid high collisions. Here, we keep it simple.
 */