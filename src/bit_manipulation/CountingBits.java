package bit_manipulation;

/**
 * 2. COUNTING BITS - number of 1 bits for every number from 0 to n
 */
public class CountingBits {

    // BASIC: run hamming weight computation independently for every number -> O(n log n) time
    public int[] countBitsBasic(int n) {
        int[] result = new int[n + 1];
        for (int i = 0; i <= n; i++) {
            result[i] = hammingWeightOptimal(i);
        }
        return result;
    }
    
    private int hammingWeightOptimal(int n) {
        int count = 0;
        while (n != 0) {
            n &= (n - 1);
            count++;
        }
        return count;
    }

    // ADVANCED: DP using the "least significant bit" relation dp[i] = dp[i/2] + (i%2) -> O(n) time, O(n) space
    public int[] countBitsAdvanced(int n) {
        int[] dp = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            dp[i] = dp[i / 2] + (i % 2); // i/2 drops the last bit, i%2 is that dropped bit
        }
        return dp;
    }

    // OPTIMAL: DP using the "lowest set bit" relation dp[i] = dp[i & (i-1)] + 1 -> O(n) time, O(n) space, same complexity
    // but demonstrates the Brian Kernighan recurrence directly (arguably more elegant / extensible)
    public int[] countBitsOptimal(int n) {
        int[] dp = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            dp[i] = dp[i & (i - 1)] + 1; // i & (i-1) removes the lowest set bit; dp of that + 1 for the removed bit
        }
        return dp;
    }
}
