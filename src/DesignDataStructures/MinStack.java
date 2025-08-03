package DesignDataStructures;

import java.util.Stack;

/*
3️⃣ Design a Min Stack
🚩 Question
Implement a stack that supports push, pop, top, and retrieving the minimum element in constant time.
CLArify the Requirements.
Operation push(X) pop(), top(),getMin()(will return current minimum in O(!) time.
No extra loop no scanning.
--------------------------------------------------------------
Core Idea
👉 Use two stacks:

mainStack: normal stack operations

minStack: keeps track of the current min at each level

How it works:

On push: push to mainStack. If minStack is empty or x ≤ minStack.peek(), push x to minStack too.

On pop: if popped element == minStack.peek(), pop minStack too.

This keeps minStack always synced with minimums.
 */
public class MinStack {
    private Stack<Integer> mainStack;
    private Stack<Integer> minStack;

    public MinStack(){
        mainStack=new Stack<>();
        minStack =new Stack<>();
    }
    public void push(int x){
        mainStack.push(x);
        //If minStack is empty or new element <= current min ,push it.
        if(minStack.isEmpty() || x<=minStack.peek()){
            minStack.push(x);
        }
    }
    public void pop(){
        int removed = mainStack.pop();
        if(removed ==minStack.peek()){
            minStack.pop();
        }
    }
    public int top(){
        return mainStack.peek();
    }
    public int getMin()
    {
        return minStack.peek();
    }

}
/*
 How to Explain in Interview
🗣️ Say this while coding:

“I maintain two stacks: mainStack and minStack.”

“When I push, I compare the new element to current min. If it’s equal or smaller, I push to minStack too.”

“When I pop, if the popped element is the min, I pop minStack too — keeping both in sync.”

“This guarantees getMin() is always O(1), since the top of minStack is always the min.”

⏱️ Time Complexity:

push, pop, top, getMin → O(1)

📦 Space Complexity:

Extra space for minStack. In worst case (strictly decreasing input), minStack has all elements. That’s acceptable.

  Edge Cases
Duplicate mins are handled because we store them all.

Stack empty? Should throw exception or return error — depends on API contract.

*/

/*
Inplace minstack
import java.util.Stack;

public class MinStack {
    private Stack<Long> stack;
    private long min;

    public MinStack() {
        stack = new Stack<>();
    }

    public void push(int val) {
        if (stack.isEmpty()) {
            stack.push((long) val);
            min = val;
        } else {
            if (val >= min) {
                stack.push((long) val);
            } else {
                // encode new min
                stack.push(2L * val - min);
                min = val;
            }
        }
    }

    public void pop() {
        if (stack.isEmpty()) return;

        long top = stack.pop();
        if (top < min) {
            // encoded value -> decode previous min
            min = 2 * min - top;
        }
    }

    public int top() {
        long top = stack.peek();
        if (top >= min) {
            return (int) top;
        } else {
            // encoded -> actual min is the real top
            return (int) min;
        }
    }

    public int getMin() {
        return (int) min;
    }
}

 */
