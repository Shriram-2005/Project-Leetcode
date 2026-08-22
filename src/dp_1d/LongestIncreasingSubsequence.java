package dp_1d;

import java.util.*;

/**
 * 4. LONGEST INCREASING SUBSEQUENCE
 */
public class LongestIncreasingSubsequence {

    // BASIC: recursion trying include/exclude each element -> O(2^n) time
    public int lengthOfLISBasic(int[] nums) {
        int maxLen = 1;
        for (int i = 0; i < nums.length; i++) {
            maxLen = Math.max(maxLen, lisHelper(nums, i, -1));
        }
        return maxLen;
    }
    
    private int lisHelper(int[] nums, int i, int prevIdx) {
        if (i == nums.length) return 0;
        int taken = 0;
        if (prevIdx == -1 || nums[i] > nums[prevIdx]) {
            taken = 1 + lisHelper(nums, i + 1, i);
        }
        int notTaken = lisHelper(nums, i + 1, prevIdx);
        return Math.max(taken, notTaken);
    }

    // ADVANCED: bottom-up DP, dp[i] = LIS ending at index i -> O(n^2) time, O(n) space
    public int lengthOfLISAdvanced(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];
        Arrays.fill(dp, 1); // every element is a subsequence of length 1 by itself
        int maxLen = 1;
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[j] < nums[i]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            maxLen = Math.max(maxLen, dp[i]);
        }
        return maxLen;
    }

    // OPTIMAL: patience sorting with binary search (maintain "tails" array) -> O(n log n) time, O(n) space
    public int lengthOfLISOptimal(int[] nums) {
        List<Integer> tails = new ArrayList<>(); // tails.get(i) = smallest tail of an increasing subseq of length i+1
        for (int num : nums) {
            int lo = 0, hi = tails.size();
            while (lo < hi) {
                int mid = lo + (hi - lo) / 2;
                if (tails.get(mid) < num) lo = mid + 1;
                else hi = mid;
            }
            if (lo == tails.size()) tails.add(num); // num extends the longest subsequence found so far
            else tails.set(lo, num); // num improves (lowers) an existing tail, doesn't change length
        }
        return tails.size();
    }
}
