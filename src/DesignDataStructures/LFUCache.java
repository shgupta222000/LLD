package DesignDataStructures;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;

/*
Question
Design and implement an LFU Cache with:

get(key): return value if exists, else -1.

put(key, value): insert/update key-value. If capacity is full, remove the least frequently used key.

If multiple keys have same frequency, remove the least recently used among them.

All operations must be O(1) average time.

✅ 1) Clarify Requirements
Fixed capacity.

Need to track frequency counts of keys.

When evicting, remove the key with lowest frequency, and if tie → remove least recently used.

Both get and put must be O(1).

Harder than LRU!

✅ 2) Core Idea
👉 Blend 3 pieces:
1️⃣ Key to Node Map: key -> Node for O(1) lookup.

2️⃣ Frequency to DLL Map: freq -> Doubly Linked List

Each frequency has its own list to maintain LRU order within that frequency.

3️⃣ Min Frequency: track the current minimum frequency to know which list to evict from.

How it works:

On get: increase frequency, move node to higher frequency list.

On put: if new, insert at freq 1. If at capacity, evict LRU node from min frequency list.
 */
public class LFUCache {
    private final int capacity;
    private int minfreq;
    private final Map<Integer, Node>keyNodeMap;
    private final Map<Integer, LinkedHashSet<Node>> freqMap;

    private static class Node{
        int key, value, freq;
        Node(int key, int value){
            this.key = key;
            this.value =value;
            this.freq =1;
        }
    }

    public LFUCache(int capacity) {
        this.capacity = capacity;
        this.minfreq =0;
        this.keyNodeMap = new HashMap<>();
        this.freqMap = new HashMap<>();
    }

    public int get(int key){
        if(!keyNodeMap.containsKey(key)){
            return -1;
        }
        Node node = keyNodeMap.get(key);
        updateFreq(node);
        return node.value;
    }
    public void put(int key, int value){
        if(capacity ==0)return;

        if(keyNodeMap.containsKey(key)){
            Node node = keyNodeMap.get(key);
            node.value =value;
            updateFreq(node);
        }else{
            if(keyNodeMap.size() ==capacity){
                LinkedHashSet<Node> minFreqList = freqMap.get(minfreq);
                Node evict =minFreqList.iterator().next();
                minFreqList.remove(evict);
                if(minFreqList.isEmpty()){
                    freqMap.remove(minfreq);
                }
                keyNodeMap.remove(evict.key);
            }
            Node newNode = new Node(key, value);
            keyNodeMap.put(key,newNode);
            freqMap.computeIfAbsent(1, ignore-> new LinkedHashSet<>()).add(newNode);
            minfreq =1; //New Node always has freq 1
        }
    }

    private void updateFreq(Node node){
            int freq = node.freq;
            LinkedHashSet<Node> nodes = freqMap.get(freq);
            nodes.remove(node);
            if(nodes.isEmpty()){
                freqMap.remove(freq);
                if(freq == minfreq)
                {
                    minfreq++;
                }
            }
            node.freq++;
            freqMap.computeIfAbsent(node.freq, ignore->new LinkedHashSet<>()).add((node));
    }
}
/*
✅ 4) How to Explain in Interview
🗣️ “LFU Cache combines LRU inside each frequency bucket.
I use keyNodeMap for O(1) lookup.
Each frequency has its own LinkedHashSet to keep insertion order → so ties resolve to LRU.
On get, I update frequency and move the node to the next frequency’s set.
On put, if full, I evict from the minimum frequency’s LinkedHashSet, which automatically gives me the LRU within that frequency.
This keeps everything O(1) average time.”

⏱️ Time Complexity:

get: O(1)

put: O(1)

Eviction: O(1) because LinkedHashSet gives O(1) remove and insertion order.

📦 Space:

O(capacity) for keys, frequency map.

✅ Edge Cases
Capacity 0? Nothing can be stored.

Ties handled naturally by LinkedHashSet order.

Correctly update minFreq when lists become empty.

✅ Why LFU is tricky:

Combines frequency counting and LRU eviction.

Many candidates fail this because they try to merge frequency maps without LRU order.
 */