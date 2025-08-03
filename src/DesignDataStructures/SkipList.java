package DesignDataStructures;

import java.util.Random;

/*
 Design a Skip List
Same style:
Clarify → Core Idea → Java Code → Explain
Question
Design and implement a Skip List:
Supports:

search(int target)

add(int num)

erase(int num)
--------------------------------------
Clarify Requirements
Data: store sorted integers.

Must support search, insert, and delete efficiently.

Average time for each operation: O(log n).

Must randomly build multiple levels to skip ahead.
--------------------------------------------------------------
 Core Idea
A Skip List is like multiple layers of linked lists:

Level 0: regular sorted linked list.

Higher levels: contain a subset of elements, acting as express lanes for faster traversal.

👉 When adding a number:

Insert it at Level 0.

Randomly decide whether to promote to higher levels.

👉 When searching:

Start at top level, move forward as far as possible, drop down a level, repeat.
 */
public class SkipList {
    static final int MAX_LEVEL =16;
    static final double P =0.5; //Probabilty for random level
    private final Node head = new Node(-1,MAX_LEVEL);
    private final Random rand = new Random();
    static class Node {
        int val;
        Node[] forward;
        Node(int val, int level){
            this.val =val;
            this.forward =new Node[level];

        }
    }

    public boolean search( int target){
        Node curr = head;
        for(int level = MAX_LEVEL-1;level>=0;level--){
            while(curr.forward[level]!=null && curr.forward[level].val<target){
                curr =curr.forward[level];
            }
        }
        curr = curr.forward[0];
        return curr!=null && curr.val ==target;
    }

    //Insert Sum

    public void add(int num){
        Node[] update = new Node[MAX_LEVEL];
        Node curr = head;

        for (int level = MAX_LEVEL - 1; level >= 0; level--) {
            while (curr.forward[level] != null && curr.forward[level].val < num) {
                curr = curr.forward[level];
            }
            update[level] = curr;
        }

        int lvl = randomLevel();
        Node newNode = new Node(num, lvl);

        for (int i = 0; i < lvl; i++) {
            newNode.forward[i] = update[i].forward[i];
            update[i].forward[i] = newNode;
        }
    }

    // Erase num
    public boolean erase(int num) {
        Node[] update = new Node[MAX_LEVEL];
        Node curr = head;

        for (int level = MAX_LEVEL - 1; level >= 0; level--) {
            while (curr.forward[level] != null && curr.forward[level].val < num) {
                curr = curr.forward[level];
            }
            update[level] = curr;
        }

        curr = curr.forward[0];
        if (curr == null || curr.val != num) {
            return false; // Not found
        }

        for (int i = 0; i < MAX_LEVEL; i++) {
            if (update[i].forward[i] != curr) {
                break;
            }
            update[i].forward[i] = curr.forward[i];
        }

        return true;
    }

    // Random level generator
    private int randomLevel() {
        int lvl = 1;
        while (rand.nextDouble() < P && lvl < MAX_LEVEL) {
            lvl++;
        }
        return lvl;
    }

}











/*
------------------------------------------------------
How to Explain in Interview
🗣️ “A Skip List is multiple layers of linked lists.
Each node has multiple forward pointers — the higher the level, the fewer nodes it contains.
Insert: find place at each level, then randomly choose node’s level, and link it in.
Search: start at highest level, skip forward, drop down.
Erase: similar to search, adjust forward pointers.”

⏱️ Time Complexity:

Expected O(log n) for search, add, erase.

📦 Space:

O(n log n) for multiple levels.

🔑 Trick:

Randomly building levels balances the list probabilistically — no rebalancing needed like in balanced trees.


 */