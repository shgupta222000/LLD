package DesignDataStructures;
/*
Design a Consistent Hashing Ring:

Distribute keys among nodes (servers) so that when nodes are added/removed, minimal keys are reassigned.

Should support:

Adding a node

Removing a node

Finding the node responsible for a given key

✅ 1) Clarify Requirements
Must distribute keys evenly among servers.

Adding/removing a server should not cause all keys to move — only a small fraction.

Use virtual nodes to balance uneven hash distribution.

Use a sorted hash ring:

Hash each node to multiple points on the ring.

Hash each key → find the first node clockwise.

✅ 2) Core Idea
👉 Core components:

Sorted Map to represent the hash ring (TreeMap).

Hash function → hash nodes and keys to integers.

Each real server has multiple virtual nodes for better distribution.

When looking up a key:

Hash the key.

Find the next node clockwise on the ring.

If you hit the end → wrap around to the first.
 */
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.UUID;

public class ConsistentHashingRing {
    private final SortedMap<Integer, String> ring = new TreeMap<>();
    private final int virtualNodes;

    public ConsistentHashingRing(int virtualNodes) {
        this.virtualNodes = virtualNodes;
    }

    // Add a node with virtual nodes
    public void addNode(String server) {
        for (int i = 0; i < virtualNodes; i++) {
            int hash = hash(server + "#" + i);
            ring.put(hash, server);
        }
    }

    // Remove all virtual nodes for a server
    public void removeNode(String server) {
        for (int i = 0; i < virtualNodes; i++) {
            int hash = hash(server + "#" + i);
            ring.remove(hash);
        }
    }

    // Get server for a key
    public String getServer(String key) {
        if (ring.isEmpty()) return null;

        int hash = hash(key);
        SortedMap<Integer, String> tailMap = ring.tailMap(hash);
        int targetHash = tailMap.isEmpty() ? ring.firstKey() : tailMap.firstKey();
        return ring.get(targetHash);
    }

    // Simple hash function
    private int hash(String key) {
        return key.hashCode() & 0x7fffffff; // positive int
    }

    // For demonstration
    public static void main(String[] args) {
        ConsistentHashingRing ring = new ConsistentHashingRing(3);

        ring.addNode("ServerA");
        ring.addNode("ServerB");
        ring.addNode("ServerC");

        String key = "myKey123";
        System.out.println("Key [" + key + "] maps to: " + ring.getServer(key));
    }
}

