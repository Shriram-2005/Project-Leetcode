package sliding_window;

import java.util.*;

/**
 * 5. SLIDING WINDOW MAXIMUM - max value in each window of size k
 */
public class SlidingWindowMaximum {

    // BASIC: for each window, scan all k elements to find max -> O(n * k) time
    public int[] maxSlidingWindowBasic(int[] nums, int k) {
        int n = nums.length;
        int[] result = new int[n - k + 1];
        for (int i = 0; i <= n - k; i++) {
            int max = Integer.MIN_VALUE;
            for (int j = i; j < i + k; j++) {
                max = Math.max(max, nums[j]);
            }
            result[i] = max;
        }
        return result;
    }

    // ADVANCED: max-heap storing (value, index), lazily discard stale indices -> O(n log n) time
    public int[] maxSlidingWindowAdvanced(int[] nums, int k) {
        int n = nums.length;
        int[] result = new int[n - k + 1];
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> b[0] - a[0]); // max-heap by value

        for (int i = 0; i < n; i++) {
            maxHeap.offer(new int[]{nums[i], i});
            if (i >= k - 1) {
                // discard entries that fell out of the current window
                while (maxHeap.peek()[1] <= i - k) {
                    maxHeap.poll();
                }
                result[i - k + 1] = maxHeap.peek()[0];
            }
        }
        return result;
    }

    // OPTIMAL: monotonic deque storing indices, front always holds the max for current window -> O(n) time
    public int[] maxSlidingWindowOptimal(int[] nums, int k) {
        int n = nums.length;
        int[] result = new int[n - k + 1];
        Deque<Integer> deque = new ArrayDeque<>(); // stores indices, values decreasing front-to-back

        for (int i = 0; i < n; i++) {
            // remove indices that are out of the current window
            while (!deque.isEmpty() && deque.peekFirst() <= i - k) {
                deque.pollFirst();
            }
            // remove smaller values from the back, they can never be the max while nums[i] is in window
            while (!deque.isEmpty() && nums[deque.peekLast()] < nums[i]) {
                deque.pollLast();
            }
            deque.offerLast(i);

            if (i >= k - 1) {
                result[i - k + 1] = nums[deque.peekFirst()]; // front is always the current max
            }
        }
        return result;
    }
}
