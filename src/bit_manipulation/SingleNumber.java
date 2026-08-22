package bit_manipulation;

import java.util.*;

/**
 * 0. SINGLE NUMBER - every element appears twice except one, find it
 */
public class SingleNumber {

    // BASIC: HashMap counting frequencies, scan for the count-1 entry -> O(n) time, O(n) space
    public int singleNumberBasic(int[] nums) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int n : nums) count.merge(n, 1, Integer::sum);
        for (Map.Entry<Integer, Integer> entry : count.entrySet()) {
            if (entry.getValue() == 1) return entry.getKey();
        }
        throw new IllegalArgumentException("No single number found");
    }

    // ADVANCED: HashSet toggling membership (add if absent, remove if present) -> O(n) time, O(n) space
    public int singleNumberAdvanced(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int n : nums) {
            if (!seen.add(n)) seen.remove(n); // second occurrence cancels the first
        }
        return seen.iterator().next(); // exactly one element remains: the unpaired number
    }

    // OPTIMAL: XOR all numbers together, pairs cancel out (a ^ a = 0), leaving only the single number -> O(n) time, O(1) space
    public int singleNumberOptimal(int[] nums) {
        int result = 0;
        for (int n : nums) {
            result ^= n; // XOR is commutative/associative; duplicates cancel, unique number survives
        }
        return result;
    }
}
