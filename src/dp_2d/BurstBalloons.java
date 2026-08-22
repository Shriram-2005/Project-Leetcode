package dp_2d;

import java.util.*;

/**
 * 4. BURST BALLOONS - max coins from bursting all balloons in some order
 */
public class BurstBalloons {

    // BASIC: plain recursion trying every balloon to burst last, in the full range -> O(n!) time
    public int maxCoinsBasic(int[] nums) {
        List<Integer> balloons = new ArrayList<>();
        for (int n : nums) balloons.add(n);
        return burstBasicHelper(balloons);
    }
    
    private int burstBasicHelper(List<Integer> balloons) {
        if (balloons.isEmpty()) return 0;
        int maxCoins = 0;
        for (int i = 0; i < balloons.size(); i++) {
            int left = (i == 0) ? 1 : balloons.get(i - 1);
            int right = (i == balloons.size() - 1) ? 1 : balloons.get(i + 1);
            int coins = left * balloons.get(i) * right;
            List<Integer> remaining = new ArrayList<>(balloons);
            remaining.remove(i);
            maxCoins = Math.max(maxCoins, coins + burstBasicHelper(remaining));
        }
        return maxCoins;
    }

    // ADVANCED: top-down memoization with padded array + interval DP thinking (burst LAST in range, not first) -> O(n^3) time
    public int maxCoinsAdvanced(int[] nums) {
        int n = nums.length;
        int[] balloons = new int[n + 2];
        balloons[0] = balloons[n + 1] = 1;
        for (int i = 0; i < n; i++) balloons[i + 1] = nums[i];

        Integer[][] memo = new Integer[n + 2][n + 2];
        return burstAdvancedHelper(balloons, 1, n, memo);
    }
    
    private int burstAdvancedHelper(int[] balloons, int lo, int hi, Integer[][] memo) {
        if (lo > hi) return 0;
        if (memo[lo][hi] != null) return memo[lo][hi];
        int best = 0;
        for (int i = lo; i <= hi; i++) {
            // treat balloon i as the LAST one burst in range [lo, hi]
            int coins = balloons[lo - 1] * balloons[i] * balloons[hi + 1]
                      + burstAdvancedHelper(balloons, lo, i - 1, memo)
                      + burstAdvancedHelper(balloons, i + 1, hi, memo);
            best = Math.max(best, coins);
        }
        return memo[lo][hi] = best;
    }

    // OPTIMAL: bottom-up interval DP -> O(n^3) time, O(n^2) space, no recursion overhead
    public int maxCoinsOptimal(int[] nums) {
        int n = nums.length;
        int[] balloons = new int[n + 2];
        balloons[0] = balloons[n + 1] = 1;
        for (int i = 0; i < n; i++) balloons[i + 1] = nums[i];

        int[][] dp = new int[n + 2][n + 2]; // dp[lo][hi] = max coins from bursting all balloons strictly between lo and hi

        for (int length = 1; length <= n; length++) {
            for (int lo = 1; lo <= n - length + 1; lo++) {
                int hi = lo + length - 1;
                for (int i = lo; i <= hi; i++) {
                    // balloon i is the last burst within [lo, hi]
                    int coins = balloons[lo - 1] * balloons[i] * balloons[hi + 1]
                              + dp[lo][i - 1] + dp[i + 1][hi];
                    dp[lo][hi] = Math.max(dp[lo][hi], coins);
                }
            }
        }
        return dp[1][n];
    }
}
