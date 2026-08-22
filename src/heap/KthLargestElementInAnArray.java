package heap;

import java.util.*;

/**
 * 1. KTH LARGEST ELEMENT IN AN ARRAY
 */
public class KthLargestElementInAnArray {

    // BASIC: sort ascending, pick from the end -> O(n log n) time
    public int findKthLargestBasic(int[] nums, int k) {
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        return sorted[sorted.length - k];
    }

    // ADVANCED: min-heap of size k -> O(n log k) time, O(k) space
    public int findKthLargestAdvanced(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int n : nums) {
            minHeap.offer(n);
            if (minHeap.size() > k) minHeap.poll(); // keep only top k largest seen
        }
        return minHeap.peek();
    }

    // OPTIMAL: Quickselect (partition-based selection) -> O(n) average time, O(1) space
    public int findKthLargestOptimal(int[] nums, int k) {
        int targetIndex = nums.length - k; // index of kth largest in sorted order
        return quickSelect(nums, 0, nums.length - 1, targetIndex);
    }
    
    private int quickSelect(int[] nums, int lo, int hi, int target) {
        int pivot = nums[hi];
        int p = lo;
        for (int i = lo; i < hi; i++) {
            if (nums[i] <= pivot) {
                swap(nums, i, p);
                p++;
            }
        }
        swap(nums, p, hi);
        if (p == target) return nums[p];
        else if (p < target) return quickSelect(nums, p + 1, hi, target);
        else return quickSelect(nums, lo, p - 1, target);
    }
    
    private void swap(int[] nums, int i, int j) {
        int temp = nums[i]; nums[i] = nums[j]; nums[j] = temp;
    }
}
