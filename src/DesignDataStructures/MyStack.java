package DesignDataStructures;
// Question
//Design and implement a Stack using only standard operations of a Queue (or two Queues).

import java.util.LinkedList;
import java.util.Queue;

//1️⃣ Implement a Stack using Queues
/*
✅ 1) Clarify Requirements
I have to mimic LIFO (Last-In-First-Out) behavior using FIFO (First-In-First-Out) structure.

I can use either one Queue cleverly or two Queues — I’ll explain both.

✅ 2) Core Idea
Option 1: Two Queues

Push: O(1)

Pop: O(n)

Keep pushing to one queue, and during pop shift all elements except last to another queue.

Option 2: One Queue

Push: O(n)

Pop: O(1)

When pushing, rotate the queue so that the last inserted comes to the front.

➡️ I’ll implement the One Queue approach — it’s simple and elegant.
 */
public class MyStack {
    private Queue<Integer>q;

    public MyStack() {
        q = new LinkedList<>();
    }

    public void push(int x) {
        q.add(x);
        for (int i = 0; i < q.size(); i++) {
            q.add(q.remove());
        }
    }

    public int pop() {
        return q.remove();
    }

    public int top() {
        return q.peek();
    }

    public boolean empty() {
        return q.isEmpty();
    }

}

/*
c++
#include <queue>
using namespace std;

class MyStack {
private:
    queue<int> q;

public:
    // Constructor
    MyStack() {
        // Initially, queue is empty.
    }

    // Push element x onto stack.
    void push(int x) {
        // First, push the new element
        q.push(x);

        // Then, rotate the queue to make the new element front
        int sz = q.size();
        for (int i = 0; i < sz - 1; i++) {
            q.push(q.front()); // push front element to back
            q.pop();           // remove front element
        }
    }

    // Removes the element on top of the stack and returns it.
    int pop() {
        // The front element is the 'top' of the stack.
        int top = q.front();
        q.pop();
        return top;
    }

    // Get the top element.
    int top() {
        return q.front();
    }

    // Return whether the stack is empty.
    bool empty() {
        return q.empty();
    }
};

 */
