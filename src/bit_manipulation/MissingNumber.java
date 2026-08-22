package bit_manipulation;

import java.util.*;

/**
 * 4. MISSING NUMBER - find the missing number in range [0, n]
 */
public class MissingNumber {

    // BASIC: sort array, scan for the first index where value != index -> O(n log n) time
    public int missingNumberBasic(int[] nums) {
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        for (int i = 0; i < sorted.length; i++) {
            if (sorted[i] != i) return i;
        }
        return sorted.length; // missing number is n itself
    }

    // ADVANCED: HashSet containing all expected numbers, remove present ones, whatever remains is missing -> O(n) time, O(n) space
    public int missingNumberAdvanced(int[] nums) {
        Set<Integer> expected = new HashSet<>();
        for (int i = 0; i <= nums.length; i++) expected.add(i);
        for (int num : nums) expected.remove(num);
        return expected.iterator().next(); // exactly one element remains
    }

    // OPTIMAL: XOR trick, XOR all indices and all values, duplicates cancel out leaving the missing number -> O(n) time, O(1) space
    public int missingNumberOptimal(int[] nums) {
        int result = nums.length; // start with n itself since indices only go up to n-1
        for (int i = 0; i < nums.length; i++) {
            result ^= i ^ nums[i]; // XOR cancels out matching pairs, missing number survives
        }
        return result;
    }
}
