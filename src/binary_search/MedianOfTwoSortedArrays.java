package binary_search;

/**
 * 5. MEDIAN OF TWO SORTED ARRAYS
 */
public class MedianOfTwoSortedArrays {

    // BASIC: merge both arrays fully, then find median -> O(m+n) time, O(m+n) space
    public double findMedianSortedArraysBasic(int[] nums1, int[] nums2) {
        int[] merged = new int[nums1.length + nums2.length];
        int i = 0, j = 0, k = 0;
        while (i < nums1.length && j < nums2.length) {
            merged[k++] = (nums1[i] <= nums2[j]) ? nums1[i++] : nums2[j++];
        }
        while (i < nums1.length) merged[k++] = nums1[i++];
        while (j < nums2.length) merged[k++] = nums2[j++];

        int n = merged.length;
        if (n % 2 == 1) return merged[n / 2];
        return (merged[n / 2 - 1] + merged[n / 2]) / 2.0;
    }

    // ADVANCED: merge only up to the median point without full array -> O((m+n)/2) time, O(1) space
    public double findMedianSortedArraysAdvanced(int[] nums1, int[] nums2) {
        int m = nums1.length, n = nums2.length;
        int total = m + n;
        int i = 0, j = 0;
        int prev = -1, curr = -1;
        for (int count = 0; count <= total / 2; count++) {
            prev = curr;
            if (i < m && (j >= n || nums1[i] <= nums2[j])) {
                curr = nums1[i++];
            } else {
                curr = nums2[j++];
            }
        }
        if (total % 2 == 1) return curr;
        return (prev + curr) / 2.0;
    }

    // OPTIMAL: binary search on the smaller array to find correct partition -> O(log(min(m,n))) time, O(1) space
    public double findMedianSortedArraysOptimal(int[] nums1, int[] nums2) {
        // ensure nums1 is the smaller array so binary search runs on the smaller side
        if (nums1.length > nums2.length) return findMedianSortedArraysOptimal(nums2, nums1);

        int m = nums1.length, n = nums2.length;
        int lo = 0, hi = m;
        int half = (m + n + 1) / 2;

        while (lo <= hi) {
            int cut1 = lo + (hi - lo) / 2; // partition index in nums1
            int cut2 = half - cut1;        // corresponding partition index in nums2

            int left1 = (cut1 == 0) ? Integer.MIN_VALUE : nums1[cut1 - 1];
            int left2 = (cut2 == 0) ? Integer.MIN_VALUE : nums2[cut2 - 1];
            int right1 = (cut1 == m) ? Integer.MAX_VALUE : nums1[cut1];
            int right2 = (cut2 == n) ? Integer.MAX_VALUE : nums2[cut2];

            if (left1 <= right2 && left2 <= right1) {
                // correct partition found
                if ((m + n) % 2 == 0) {
                    return (Math.max(left1, left2) + Math.min(right1, right2)) / 2.0;
                } else {
                    return Math.max(left1, left2);
                }
            } else if (left1 > right2) {
                hi = cut1 - 1; // move partition left in nums1
            } else {
                lo = cut1 + 1; // move partition right in nums1
            }
        }
        throw new IllegalArgumentException("Input arrays are not sorted properly");
    }
}
