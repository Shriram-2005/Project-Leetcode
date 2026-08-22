package binary_search;

/**
 * 2. SEARCH IN ROTATED SORTED ARRAY
 */
public class SearchInRotatedSortedArray {

    // BASIC: linear scan -> O(n) time (correct but ignores sorted/rotated structure)
    public int searchRotatedBasic(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target) return i;
        }
        return -1;
    }

    // ADVANCED: find pivot (rotation point) first, then binary search the correct half -> O(log n) time
    public int searchRotatedAdvanced(int[] nums, int target) {
        int n = nums.length;
        int lo = 0, hi = n - 1;
        // step 1: find index of the smallest element (the pivot)
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] > nums[hi]) lo = mid + 1;
            else hi = mid;
        }
        int pivot = lo;
        // step 2: decide which half target is in, binary search that half
        lo = 0; hi = n - 1;
        if (target >= nums[pivot] && target <= nums[n - 1]) {
            lo = pivot;
        } else {
            hi = pivot - 1;
        }
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] == target) return mid;
            else if (nums[mid] < target) lo = mid + 1;
            else hi = mid - 1;
        }
        return -1;
    }

    // OPTIMAL: single-pass modified binary search, no separate pivot step -> O(log n) time, O(1) space
    public int searchRotatedOptimal(int[] nums, int target) {
        int lo = 0, hi = nums.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] == target) return mid;

            if (nums[lo] <= nums[mid]) {
                // left half [lo..mid] is sorted
                if (target >= nums[lo] && target < nums[mid]) {
                    hi = mid - 1;
                } else {
                    lo = mid + 1;
                }
            } else {
                // right half [mid..hi] is sorted
                if (target > nums[mid] && target <= nums[hi]) {
                    lo = mid + 1;
                } else {
                    hi = mid - 1;
                }
            }
        }
        return -1;
    }
}
