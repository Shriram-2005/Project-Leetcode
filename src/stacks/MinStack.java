package stacks;

import java.util.*;

/**
 * 2. MIN STACK - stack supporting push/pop/top/getMin all O(1)
 */
public class MinStack {

    // BASIC: recompute min every time by scanning entire stack -> getMin is O(n)
    public static class MinStackBasic {
        private final List<Integer> data = new ArrayList<>();
        public void push(int val) { data.add(val); }
        public void pop() { data.remove(data.size() - 1); }
        public int top() { return data.get(data.size() - 1); }
        public int getMin() {
            int min = Integer.MAX_VALUE;
            for (int v : data) min = Math.min(min, v); // O(n) scan every call
            return min;
        }
    }

    // ADVANCED: maintain a parallel min-stack -> O(1) all ops, but O(n) extra space always
    public static class MinStackAdvanced {
        private final Deque<Integer> stack = new ArrayDeque<>();
        private final Deque<Integer> minStack = new ArrayDeque<>();
        public void push(int val) {
            stack.push(val);
            // push current min onto minStack (duplicate current min if val isn't smaller)
            minStack.push(minStack.isEmpty() ? val : Math.min(val, minStack.peek()));
        }
        public void pop() {
            stack.pop();
            minStack.pop();
        }
        public int top() { return stack.peek(); }
        public int getMin() { return minStack.peek(); }
    }

    // OPTIMAL: single stack storing (value, minSoFar) as encoded pairs -> O(1) ops, less overhead than two stacks
    public static class MinStackOptimal {
        private final Deque<long[]> stack = new ArrayDeque<>(); // [value, minSoFar]
        public void push(int val) {
            long currentMin = stack.isEmpty() ? val : Math.min(val, stack.peek()[1]);
            stack.push(new long[]{val, currentMin});
        }
        public void pop() { stack.pop(); }
        public int top() { return (int) stack.peek()[0]; }
        public int getMin() { return (int) stack.peek()[1]; }
    }
}
