package binary_search;

/**
 * 1. BINARY SEARCH - classic search in sorted array
 */
public class BinarySearch {

    // BASIC: linear scan -> O(n) time (ignores that array is sorted)
    public int searchBasic(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target) return i;
        }
        return -1;
    }

    // ADVANCED: recursive binary search -> O(log n) time, O(log n) space (call stack)
    public int searchAdvanced(int[] nums, int target) {
        return binarySearchRecursive(nums, target, 0, nums.length - 1);
    }
    
    private int binarySearchRecursive(int[] nums, int target, int lo, int hi) {
        if (lo > hi) return -1;
        int mid = lo + (hi - lo) / 2;
        if (nums[mid] == target) return mid;
        if (nums[mid] < target) return binarySearchRecursive(nums, target, mid + 1, hi);
        return binarySearchRecursive(nums, target, lo, mid - 1);
    }

    // OPTIMAL: iterative binary search -> O(log n) time, O(1) space
    public int searchOptimal(int[] nums, int target) {
        int lo = 0, hi = nums.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2; // avoids overflow vs (lo+hi)/2
            if (nums[mid] == target) return mid;
            else if (nums[mid] < target) lo = mid + 1;
            else hi = mid - 1;
        }
        return -1;
    }
}
