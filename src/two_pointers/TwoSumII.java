package two_pointers;

/**
 * 5. TWO SUM II (sorted input array, 1-indexed result)
 */
public class TwoSumII {

    // BASIC: nested loop -> O(n^2) time (ignores the fact array is sorted)
    public int[] twoSumIIBasic(int[] numbers, int target) {
        for (int i = 0; i < numbers.length; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] + numbers[j] == target) {
                    return new int[]{i + 1, j + 1}; // 1-indexed
                }
            }
        }
        return new int[]{-1, -1};
    }

    // ADVANCED: binary search for complement of each element -> O(n log n) time
    public int[] twoSumIIAdvanced(int[] numbers, int target) {
        for (int i = 0; i < numbers.length; i++) {
            int complement = target - numbers[i];
            int lo = i + 1, hi = numbers.length - 1;
            while (lo <= hi) {
                int mid = lo + (hi - lo) / 2;
                if (numbers[mid] == complement) {
                    return new int[]{i + 1, mid + 1};
                } else if (numbers[mid] < complement) {
                    lo = mid + 1;
                } else {
                    hi = mid - 1;
                }
            }
        }
        return new int[]{-1, -1};
    }

    // OPTIMAL: two pointers exploiting sorted order -> O(n) time, O(1) space
    public int[] twoSumIIOptimal(int[] numbers, int target) {
        int left = 0, right = numbers.length - 1;
        while (left < right) {
            int sum = numbers[left] + numbers[right];
            if (sum == target) {
                return new int[]{left + 1, right + 1}; // problem expects 1-indexed answer
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return new int[]{-1, -1};
    }
}
