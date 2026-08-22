package dp_1d;

import java.util.*;

/**
 * 3. COIN CHANGE - fewest coins to make up an amount
 */
public class CoinChange {

    // BASIC: plain recursion trying every coin at each step -> O(coins^amount) time, exponential
    public int coinChangeBasic(int[] coins, int amount) {
        int result = coinChangeBasicHelper(coins, amount);
        return result == Integer.MAX_VALUE ? -1 : result;
    }
    
    private int coinChangeBasicHelper(int[] coins, int remaining) {
        if (remaining == 0) return 0;
        if (remaining < 0) return Integer.MAX_VALUE;
        int min = Integer.MAX_VALUE;
        for (int coin : coins) {
            int res = coinChangeBasicHelper(coins, remaining - coin);
            if (res != Integer.MAX_VALUE) min = Math.min(min, res + 1);
        }
        return min;
    }

    // ADVANCED: top-down memoization -> O(amount * coins) time, O(amount) space
    public int coinChangeAdvanced(int[] coins, int amount) {
        int[] memo = new int[amount + 1];
        Arrays.fill(memo, -2); // -2 = not computed yet
        int result = coinChangeAdvancedHelper(coins, amount, memo);
        return result == Integer.MAX_VALUE ? -1 : result;
    }
    
    private int coinChangeAdvancedHelper(int[] coins, int remaining, int[] memo) {
        if (remaining == 0) return 0;
        if (remaining < 0) return Integer.MAX_VALUE;
        if (memo[remaining] != -2) return memo[remaining];
        int min = Integer.MAX_VALUE;
        for (int coin : coins) {
            int res = coinChangeAdvancedHelper(coins, remaining - coin, memo);
            if (res != Integer.MAX_VALUE) min = Math.min(min, res + 1);
        }
        return memo[remaining] = min;
    }

    // OPTIMAL: bottom-up DP array -> O(amount * coins) time, O(amount) space, no recursion overhead
    public int coinChangeOptimal(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1); // sentinel value larger than any possible answer
        dp[0] = 0;
        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (coin <= i) {
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }
            }
        }
        return dp[amount] > amount ? -1 : dp[amount];
    }
}
