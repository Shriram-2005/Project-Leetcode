package greedy;

import java.util.*;

/**
 * 2b. JUMP GAME II - minimum number of jumps to reach the last index
 */
public class JumpGameII {

    // BASIC: recursion trying every jump length, take the min over all choices -> O(n^n) time worst case, extremely slow
    public int jumpBasic(int[] nums) {
        return jumpBasicHelper(nums, 0);
    }
    
    private int jumpBasicHelper(int[] nums, int pos) {
        if (pos >= nums.length - 1) return 0;
        int minJumps = Integer.MAX_VALUE;
        for (int step = 1; step <= nums[pos]; step++) {
            if (pos + step < nums.length) {
                int jumps = jumpBasicHelper(nums, pos + step);
                if (jumps != Integer.MAX_VALUE) minJumps = Math.min(minJumps, jumps + 1);
            }
        }
        return minJumps;
    }

    // ADVANCED: DP, dp[i] = min jumps to reach index i -> O(n^2) time, O(n) space
    public int jumpAdvanced(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;
        for (int i = 0; i < n; i++) {
            if (dp[i] == Integer.MAX_VALUE) continue;
            for (int step = 1; step <= nums[i] && i + step < n; step++) {
                dp[i + step] = Math.min(dp[i + step], dp[i] + 1);
            }
        }
        return dp[n - 1];
    }

    // OPTIMAL: greedy BFS-style level tracking (implicit levels via "current jump boundary") -> O(n) time, O(1) space
    public int jumpOptimal(int[] nums) {
        int jumps = 0, currentEnd = 0, farthest = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);
            if (i == currentEnd) {
                // we've explored every position reachable within the current jump count; take the next jump
                jumps++;
                currentEnd = farthest;
            }
        }
        return jumps;
    }
}
