package greedy;

/**
 * 1. MAXIMUM SUBARRAY (Kadane's problem)
 */
public class MaximumSubarray {

    // BASIC: check every subarray sum -> O(n^2) time
    public int maxSubArrayBasic(int[] nums) {
        int maxSum = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            int sum = 0;
            for (int j = i; j < nums.length; j++) {
                sum += nums[j];
                maxSum = Math.max(maxSum, sum);
            }
        }
        return maxSum;
    }

    // ADVANCED: prefix sums + track min prefix seen so far -> O(n) time, O(n) space
    public int maxSubArrayAdvanced(int[] nums) {
        int n = nums.length;
        int[] prefix = new int[n + 1];
        for (int i = 0; i < n; i++) prefix[i + 1] = prefix[i] + nums[i];

        int maxSum = Integer.MIN_VALUE, minPrefix = 0;
        for (int i = 1; i <= n; i++) {
            maxSum = Math.max(maxSum, prefix[i] - minPrefix);
            minPrefix = Math.min(minPrefix, prefix[i]);
        }
        return maxSum;
    }

    // OPTIMAL: Kadane's algorithm, single pass tracking running sum -> O(n) time, O(1) space
    public int maxSubArrayOptimal(int[] nums) {
        int maxSum = nums[0];
        int currentSum = nums[0];
        for (int i = 1; i < nums.length; i++) {
            // either extend the previous subarray, or start fresh at nums[i]
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            maxSum = Math.max(maxSum, currentSum);
        }
        return maxSum;
    }
}
