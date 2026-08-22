package arrays_and_hashing;

import java.util.*;

/**
 * 3. CONTAINS DUPLICATE
 * Return true if any value appears at least twice in the array.
 */
public class ContainsDuplicate {

    // BASIC: nested loop comparison -> O(n^2) time, O(1) space
    public boolean containsDuplicateBasic(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == nums[j]) return true;
            }
        }
        return false;
    }

    // ADVANCED: sort then check adjacent elements -> O(n log n) time, O(1) extra space
    public boolean containsDuplicateAdvanced(int[] nums) {
        int[] sorted = nums.clone(); // avoid mutating input
        Arrays.sort(sorted);
        for (int i = 0; i < sorted.length - 1; i++) {
            if (sorted[i] == sorted[i + 1]) return true; // duplicates end up adjacent after sort
        }
        return false;
    }

    // OPTIMAL: HashSet single pass -> O(n) time, O(n) space
    public boolean containsDuplicateOptimal(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int num : nums) {
            if (!seen.add(num)) return true; // add() returns false if already present
        }
        return false;
    }
}
