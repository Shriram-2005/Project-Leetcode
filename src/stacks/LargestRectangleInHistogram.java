package stacks;

import java.util.*;

/**
 * 5. LARGEST RECTANGLE IN HISTOGRAM
 */
public class LargestRectangleInHistogram {

    // BASIC: for each bar, expand left/right to find max width at that height -> O(n^2) time
    public int largestRectangleAreaBasic(int[] heights) {
        int maxArea = 0;
        for (int i = 0; i < heights.length; i++) {
            int height = heights[i];
            int left = i, right = i;
            while (left > 0 && heights[left - 1] >= height) left--;
            while (right < heights.length - 1 && heights[right + 1] >= height) right++;
            maxArea = Math.max(maxArea, height * (right - left + 1));
        }
        return maxArea;
    }

    // ADVANCED: divide and conquer, find min in range, recurse on left/right -> O(n log n) average, O(n^2) worst
    public int largestRectangleAreaAdvanced(int[] heights) {
        return divideConquer(heights, 0, heights.length - 1);
    }
    
    private int divideConquer(int[] heights, int lo, int hi) {
        if (lo > hi) return 0;
        int minIndex = lo;
        for (int i = lo; i <= hi; i++) {
            if (heights[i] < heights[minIndex]) minIndex = i;
        }
        // best area is either: rectangle using the min height across the whole range,
        // or entirely within the left part, or entirely within the right part
        int currentArea = heights[minIndex] * (hi - lo + 1);
        int leftArea = divideConquer(heights, lo, minIndex - 1);
        int rightArea = divideConquer(heights, minIndex + 1, hi);
        return Math.max(currentArea, Math.max(leftArea, rightArea));
    }

    // OPTIMAL: monotonic increasing stack of indices -> O(n) time, O(n) space
    public int largestRectangleAreaOptimal(int[] heights) {
        Deque<Integer> stack = new ArrayDeque<>(); // indices with increasing heights
        int maxArea = 0;
        int n = heights.length;

        for (int i = 0; i <= n; i++) {
            // sentinel height 0 at the end forces remaining stack to be flushed
            int currentHeight = (i == n) ? 0 : heights[i];
            while (!stack.isEmpty() && heights[stack.peek()] >= currentHeight) {
                int height = heights[stack.pop()];
                // width extends from the new stack top + 1 to i - 1
                int width = stack.isEmpty() ? i : i - stack.peek() - 1;
                maxArea = Math.max(maxArea, height * width);
            }
            stack.push(i);
        }
        return maxArea;
    }
}
