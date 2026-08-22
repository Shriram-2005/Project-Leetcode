package two_pointers;

import java.util.*;

/**
 * 2. 3SUM - find all unique triplets that sum to zero
 */
public class ThreeSum {

    // BASIC: three nested loops + set to dedupe -> O(n^3) time
    public List<List<Integer>> threeSumBasic(int[] nums) {
        Set<List<Integer>> resultSet = new HashSet<>();
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                for (int k = j + 1; k < n; k++) {
                    if (nums[i] + nums[j] + nums[k] == 0) {
                        List<Integer> triplet = Arrays.asList(nums[i], nums[j], nums[k]);
                        List<Integer> sortedTriplet = new ArrayList<>(triplet);
                        Collections.sort(sortedTriplet);
                        resultSet.add(sortedTriplet); // set dedupes identical triplets
                    }
                }
            }
        }
        return new ArrayList<>(resultSet);
    }

    // ADVANCED: sort + hashset per fixed first element -> O(n^2) time, O(n) space
    public List<List<Integer>> threeSumAdvanced(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        int n = nums.length;
        for (int i = 0; i < n - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue; // skip duplicate anchors
            Set<Integer> seen = new HashSet<>();
            for (int j = i + 1; j < n; j++) {
                int complement = -nums[i] - nums[j];
                if (seen.contains(complement)) {
                    result.add(Arrays.asList(nums[i], complement, nums[j]));
                    // move forward past duplicates of nums[j] to avoid duplicate triplets
                    while (j + 1 < n && nums[j] == nums[j + 1]) j++;
                }
                seen.add(nums[j]);
            }
        }
        return result;
    }

    // OPTIMAL: sort + two pointers per anchor -> O(n^2) time, O(1) extra space (excluding output/sort)
    public List<List<Integer>> threeSumOptimal(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        int n = nums.length;
        for (int i = 0; i < n - 2; i++) {
            if (nums[i] > 0) break; // sorted array: no way to reach zero if smallest is positive
            if (i > 0 && nums[i] == nums[i - 1]) continue; // skip duplicate anchors

            int left = i + 1, right = n - 1;
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum == 0) {
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    left++;
                    right--;
                    while (left < right && nums[left] == nums[left - 1]) left++; // skip dup
                    while (left < right && nums[right] == nums[right + 1]) right--; // skip dup
                } else if (sum < 0) {
                    left++; // need bigger sum
                } else {
                    right--; // need smaller sum
                }
            }
        }
        return result;
    }
}
