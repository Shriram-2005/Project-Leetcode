package dp_1d;

import java.util.*;

/**
 * 1. CLIMBING STAIRS
 */
public class ClimbingStairs {

    // BASIC: plain recursion, recompute overlapping subproblems -> O(2^n) time
    public int climbStairsBasic(int n) {
        if (n <= 2) return n;
        return climbStairsBasic(n - 1) + climbStairsBasic(n - 2);
    }

    // ADVANCED: recursion + memoization -> O(n) time, O(n) space
    public int climbStairsAdvanced(int n) {
        int[] memo = new int[n + 1];
        Arrays.fill(memo, -1);
        return climbHelper(n, memo);
    }
    
    private int climbHelper(int n, int[] memo) {
        if (n <= 2) return n;
        if (memo[n] != -1) return memo[n];
        return memo[n] = climbHelper(n - 1, memo) + climbHelper(n - 2, memo);
    }

    // OPTIMAL: bottom-up with two rolling variables -> O(n) time, O(1) space
    public int climbStairsOptimal(int n) {
        if (n <= 2) return n;
        int prev2 = 1, prev1 = 2;
        for (int i = 3; i <= n; i++) {
            int curr = prev1 + prev2;
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }
}
