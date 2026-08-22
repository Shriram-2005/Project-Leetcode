package backtracking;

import java.util.*;

/**
 * 3. PERMUTATIONS - all permutations of distinct integers
 */
public class Permutations {

    // BASIC: build permutations by inserting each new number into every position of existing permutations -> O(n!) time
    public List<List<Integer>> permuteBasic(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        result.add(new ArrayList<>());
        for (int num : nums) {
            List<List<Integer>> newResult = new ArrayList<>();
            for (List<Integer> perm : result) {
                for (int i = 0; i <= perm.size(); i++) {
                    List<Integer> newPerm = new ArrayList<>(perm);
                    newPerm.add(i, num);
                    newResult.add(newPerm);
                }
            }
            result = newResult;
        }
        return result;
    }

    // ADVANCED: backtracking with a "used" boolean array -> O(n!) time, O(n) extra space
    public List<List<Integer>> permuteAdvanced(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        boolean[] used = new boolean[nums.length];
        backtrackPermute(nums, used, new ArrayList<>(), result);
        return result;
    }
    
    private void backtrackPermute(int[] nums, boolean[] used, List<Integer> curr, List<List<Integer>> result) {
        if (curr.size() == nums.length) {
            result.add(new ArrayList<>(curr));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue;
            used[i] = true;
            curr.add(nums[i]);
            backtrackPermute(nums, used, curr, result);
            curr.remove(curr.size() - 1);
            used[i] = false;
        }
    }

    // OPTIMAL: backtracking via in-place swapping, no extra "used" array needed -> O(n!) time, O(1) extra space
    public List<List<Integer>> permuteOptimal(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrackSwap(nums, 0, result);
        return result;
    }
    
    private void backtrackSwap(int[] nums, int start, List<List<Integer>> result) {
        if (start == nums.length) {
            List<Integer> perm = new ArrayList<>();
            for (int n : nums) perm.add(n);
            result.add(perm);
            return;
        }
        for (int i = start; i < nums.length; i++) {
            swap(nums, start, i);
            backtrackSwap(nums, start + 1, result);
            swap(nums, start, i); // swap back (undo) for the next iteration
        }
    }
    
    private void swap(int[] nums, int i, int j) {
        int t = nums[i]; nums[i] = nums[j]; nums[j] = t;
    }
}
