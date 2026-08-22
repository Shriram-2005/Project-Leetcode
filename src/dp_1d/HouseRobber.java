package dp_1d;

import java.util.*;

/**
 * 2. HOUSE ROBBER
 */
public class HouseRobber {

    // BASIC: recursion trying rob/skip at each house -> O(2^n) time
    public int robBasic(int[] nums) {
        return robBasicHelper(nums, 0);
    }
    
    private int robBasicHelper(int[] nums, int i) {
        if (i >= nums.length) return 0;
        int robThis = nums[i] + robBasicHelper(nums, i + 2);
        int skipThis = robBasicHelper(nums, i + 1);
        return Math.max(robThis, skipThis);
    }

    // ADVANCED: top-down memoization -> O(n) time, O(n) space
    public int robAdvanced(int[] nums) {
        int[] memo = new int[nums.length];
        Arrays.fill(memo, -1);
        return robAdvancedHelper(nums, 0, memo);
    }
    
    private int robAdvancedHelper(int[] nums, int i, int[] memo) {
        if (i >= nums.length) return 0;
        if (memo[i] != -1) return memo[i];
        int robThis = nums[i] + robAdvancedHelper(nums, i + 2, memo);
        int skipThis = robAdvancedHelper(nums, i + 1, memo);
        return memo[i] = Math.max(robThis, skipThis);
    }

    // OPTIMAL: bottom-up with two rolling variables -> O(n) time, O(1) space
    public int robOptimal(int[] nums) {
        int prevMax = 0, currMax = 0;
        for (int num : nums) {
            int temp = Math.max(currMax, prevMax + num); // rob current or keep previous best
            prevMax = currMax;
            currMax = temp;
        }
        return currMax;
    }
}
