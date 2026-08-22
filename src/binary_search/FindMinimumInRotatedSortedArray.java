package binary_search;

/**
 * 3. FIND MINIMUM IN ROTATED SORTED ARRAY
 */
public class FindMinimumInRotatedSortedArray {

    // BASIC: linear scan for the minimum -> O(n) time
    public int findMinBasic(int[] nums) {
        int min = nums[0];
        for (int n : nums) min = Math.min(min, n);
        return min;
    }

    // ADVANCED: binary search comparing mid to the first element -> O(log n), slightly less clean logic
    public int findMinAdvanced(int[] nums) {
        int lo = 0, hi = nums.length - 1;
        if (nums[lo] <= nums[hi]) return nums[lo]; // already sorted, not rotated
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] > nums[0]) {
                lo = mid + 1; // min is to the right
            } else {
                hi = mid; // min is at mid or to the left
            }
        }
        return nums[lo];
    }

    // OPTIMAL: binary search comparing mid to hi (cleaner, handles all edge cases uniformly) -> O(log n), O(1) space
    public int findMinOptimal(int[] nums) {
        int lo = 0, hi = nums.length - 1;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] > nums[hi]) {
                // minimum must be to the right of mid
                lo = mid + 1;
            } else {
                // nums[mid] <= nums[hi] means minimum is at mid or to the left
                hi = mid;
            }
        }
        return nums[lo]; // lo == hi at this point, pointing at the minimum
    }
}
