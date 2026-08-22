package dp_2d;

import java.util.*;

/**
 * 1. UNIQUE PATHS - paths from top-left to bottom-right of an m x n grid
 */
public class UniquePaths {

    // BASIC: plain recursion -> O(2^(m+n)) time, exponential
    public int uniquePathsBasic(int m, int n) {
        if (m == 1 || n == 1) return 1;
        return uniquePathsBasic(m - 1, n) + uniquePathsBasic(m, n - 1);
    }

    // ADVANCED: top-down memoization -> O(m*n) time, O(m*n) space
    public int uniquePathsAdvanced(int m, int n) {
        Integer[][] memo = new Integer[m + 1][n + 1];
        return uniquePathsHelper(m, n, memo);
    }
    
    private int uniquePathsHelper(int m, int n, Integer[][] memo) {
        if (m == 1 || n == 1) return 1;
        if (memo[m][n] != null) return memo[m][n];
        return memo[m][n] = uniquePathsHelper(m - 1, n, memo) + uniquePathsHelper(m, n - 1, memo);
    }

    // OPTIMAL: bottom-up DP with a single 1-D rolling array -> O(m*n) time, O(n) space
    public int uniquePathsOptimal(int m, int n) {
        int[] dp = new int[n];
        Arrays.fill(dp, 1); // first row: only one way to reach any cell (all rights)
        for (int row = 1; row < m; row++) {
            for (int col = 1; col < n; col++) {
                dp[col] += dp[col - 1]; // dp[col] currently holds value from row above; add value from left
            }
        }
        return dp[n - 1];
    }
}
