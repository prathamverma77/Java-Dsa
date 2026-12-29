package phase3;

import java.util.ArrayList;
import java.util.List;

public class MinStack {

    private List<Integer> stack;    // holds actual values
    private List<Integer> minStack; // holds minimum at each depth

    public MinStack() {
        stack = new ArrayList<>();
        minStack = new ArrayList<>();
    }

    public void push(int val) {
        stack.add(val);

        // Push the new minimum (or the old min if val is larger)
        if (minStack.isEmpty() || val <= minStack.get(minStack.size() - 1)) {
            minStack.add(val);
        } else {
            minStack.add(minStack.get(minStack.size() - 1));
        }
    }

    public void pop() {
        stack.remove(stack.size() - 1);
        minStack.remove(minStack.size() - 1);
    }

    public int top() {
        return stack.get(stack.size() - 1);
    }

    public int getMin() {
        return minStack.get(minStack.size() - 1);
    }

    // ---------- Test ----------
    public static void main(String[] args) {
        MinStack ms = new MinStack();
        ms.push(-2);
        ms.push(0);
        ms.push(-3);
        System.out.println(ms.getMin());
        ms.pop();
        System.out.println(ms.top());
        System.out.println(ms.getMin());

        MinStack dup = new MinStack();
        dup.push(2);
        dup.push(2);
        dup.pop();
        System.out.println(dup.getMin());
    }
}