package greedy;

/**
 * 2. JUMP GAME - can you reach the last index?
 */
public class JumpGame {

    // BASIC: recursion trying every possible jump length from each index -> O(2^n) time worst case
    public boolean canJumpBasic(int[] nums) {
        return canJumpHelper(nums, 0);
    }
    
    private boolean canJumpHelper(int[] nums, int pos) {
        if (pos >= nums.length - 1) return true;
        for (int step = nums[pos]; step >= 1; step--) {
            if (canJumpHelper(nums, pos + step)) return true;
        }
        return false;
    }

    // ADVANCED: DP marking each index as reachable or not -> O(n^2) time, O(n) space
    public boolean canJumpAdvanced(int[] nums) {
        int n = nums.length;
        boolean[] reachable = new boolean[n];
        reachable[0] = true;
        for (int i = 0; i < n; i++) {
            if (!reachable[i]) continue;
            for (int step = 1; step <= nums[i] && i + step < n; step++) {
                reachable[i + step] = true;
            }
        }
        return reachable[n - 1];
    }

    // OPTIMAL: greedy, track the farthest reachable index scanning left to right -> O(n) time, O(1) space
    public boolean canJumpOptimal(int[] nums) {
        int farthest = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i > farthest) return false; // this index is unreachable, stuck
            farthest = Math.max(farthest, i + nums[i]);
            if (farthest >= nums.length - 1) return true; // early exit once last index is reachable
        }
        return true;
    }
}
