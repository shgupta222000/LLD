package DesignDataStructures;
/*
Design and implement a simple Bloom Filter:

add(String s)

mightContain(String s)
--------------------------------------------------------------------

Clarify Requirements
Bloom Filter is a probabilistic data structure:

Can return false positives (may say “yes” when item not actually added).

Never returns false negatives (never says “no” if item was added).

Uses multiple hash functions → sets multiple bits in a bit array.

Memory-efficient for huge sets.

Typical for large-scale systems like spam filters, caches, or big web crawlers.
-------------------------------------------------------------------------
 Core Idea
Maintain a bit array.

Use k independent hash functions.

To add: hash the item k ways, set k bits.

To mightContain: hash the item k ways, check if all k bits are 1.
 */
import java.util.BitSet;

public class BloomFilter {
    private static final int SIZE = 1000; // size of bit array
    private static final int HASH_COUNT = 3; // number of hash functions

    private BitSet bitset;

    public BloomFilter() {
        bitset = new BitSet(SIZE);
    }

    // Add a string to Bloom Filter
    public void add(String s) {
        for (int i = 0; i < HASH_COUNT; i++) {
            int hash = hash(s, i);
            bitset.set(hash);
        }
    }

    // Check if string might be in Bloom Filter
    public boolean mightContain(String s) {
        for (int i = 0; i < HASH_COUNT; i++) {
            int hash = hash(s, i);
            if (!bitset.get(hash)) {
                return false;
            }
        }
        return true;
    }

    // Simple hash function variant: base hash + i * secondary hash
    private int hash(String s, int i) {
        int h1 = s.hashCode();
        int h2 = s.hashCode() >>> 16; // simple secondary hash
        int combined = h1 + i * h2;
        return Math.abs(combined) % SIZE;
    }
}

/*
How to Explain in Interview
🗣️ “A Bloom Filter uses a bit array and multiple hash functions to compactly represent set membership.
To add an element, I hash it multiple ways and set those bits.
To test, I hash the same ways and check if all bits are set.
If any bit is 0, we know for sure it’s not present.
If all bits are 1, we say ‘might contain’ — there’s a probability of false positive.”

⏱️ Time Complexity:

add → O(k)

mightContain → O(k)

📦 Space:

Bit array size + no actual storage of elements → very space-efficient.

✅ Edge Cases
False positive probability depends on bit array size, k, and number of items.

Use good independent hash functions for production (e.g., MurmurHash).

Does not support remove! (Classic Bloom Filter cannot remove elements safely.)

✅ Real-World Note
👉 Bloom Filters are hugely used in caching (e.g., checking if a key is probably in disk or DB before querying).

 */