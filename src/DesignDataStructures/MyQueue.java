package DesignDataStructures;

import java.util.Stack;

/*
2️⃣ Implement a Queue using Stacks — Java Version
First in first out
use two stack
one instack enquue--->
second outstack for deque--->

 */
public class MyQueue {
    private Stack<Integer> inStack;
    private Stack<Integer> outStack;

    public MyQueue() {
        inStack = new Stack<>();
        outStack = new Stack<>();
    }

    public void push(int x) {
        inStack.push(x);
    }

    public int pop() {
        shiftStack();
        return outStack.pop();
    }

    public int peek() {
        shiftStack();
        return outStack.peek();
    }

    public boolean empty() {
        return inStack.isEmpty() && outStack.isEmpty();
    }

    private void shiftStack() {
        if (outStack.isEmpty()) {
            while (!inStack.isEmpty()) {
                outStack.push(inStack.pop());
            }
        }
    }

}
