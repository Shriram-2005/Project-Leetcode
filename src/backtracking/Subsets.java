package backtracking;

import java.util.*;

/**
 * 1. SUBSETS - all possible subsets of a set of distinct integers
 */
public class Subsets {

    // BASIC: iterative bit-masking, each bitmask from 0 to 2^n-1 represents a subset -> O(n * 2^n) time
    public List<List<Integer>> subsetsBasic(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        int n = nums.length;
        for (int mask = 0; mask < (1 << n); mask++) {
            List<Integer> subset = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) subset.add(nums[i]); // bit i set means include nums[i]
            }
            result.add(subset);
        }
        return result;
    }

    // ADVANCED: iterative "build up" approach, each new number doubles the existing subsets -> O(n * 2^n) time
    public List<List<Integer>> subsetsAdvanced(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        result.add(new ArrayList<>()); // start with empty subset
        for (int num : nums) {
            int size = result.size();
            for (int i = 0; i < size; i++) {
                List<Integer> newSubset = new ArrayList<>(result.get(i));
                newSubset.add(num);
                result.add(newSubset);
            }
        }
        return result;
    }

    // OPTIMAL: classic backtracking, include/exclude each element -> O(n * 2^n) time, cleanest recursive form
    public List<List<Integer>> subsetsOptimal(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrackSubsets(nums, 0, new ArrayList<>(), result);
        return result;
    }
    
    private void backtrackSubsets(int[] nums, int start, List<Integer> current, List<List<Integer>> result) {
        result.add(new ArrayList<>(current)); // every state along the way is a valid subset
        for (int i = start; i < nums.length; i++) {
            current.add(nums[i]);
            backtrackSubsets(nums, i + 1, current, result); // move forward, never revisit earlier indices
            current.remove(current.size() - 1); // undo choice (the "backtrack" step)
        }
    }
}
