package arrays_and_hashing;

import java.util.*;

/**
 * 1. TWO SUM
 * Given array of ints and a target, return indices of two numbers that add to target.
 */
public class TwoSum {

    // BASIC: check every pair -> O(n^2) time, O(1) space
    public int[] twoSumBasic(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                // brute force check every combination
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1, -1}; // not found
    }

    // ADVANCED: sort + two pointers -> O(n log n) time, but loses original indices unless tracked
    public int[] twoSumAdvanced(int[] nums, int target) {
        int n = nums.length;
        int[][] indexed = new int[n][2]; // [value, originalIndex]
        for (int i = 0; i < n; i++) {
            indexed[i][0] = nums[i];
            indexed[i][1] = i;
        }
        // sort by value so we can use two-pointer technique
        Arrays.sort(indexed, (a, b) -> a[0] - b[0]);

        int left = 0, right = n - 1;
        while (left < right) {
            int sum = indexed[left][0] + indexed[right][0];
            if (sum == target) {
                return new int[]{indexed[left][1], indexed[right][1]};
            } else if (sum < target) {
                left++; // need a bigger sum
            } else {
                right--; // need a smaller sum
            }
        }
        return new int[]{-1, -1};
    }

    // OPTIMAL: single pass hashmap -> O(n) time, O(n) space
    public int[] twoSumOptimal(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>(); // value -> index
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (seen.containsKey(complement)) {
                return new int[]{seen.get(complement), i};
            }
            seen.put(nums[i], i); // store AFTER checking, avoids using same element twice
        }
        return new int[]{-1, -1};
    }
}
