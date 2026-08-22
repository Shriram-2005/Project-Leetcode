package arrays_and_hashing;

import java.util.*;

/**
 * 5. TOP K FREQUENT ELEMENTS
 * Return the k most frequent elements in the array.
 */
public class TopKFrequentElements {

    // BASIC: count frequencies, sort all entries by frequency -> O(n log n) time
    public int[] topKFrequentBasic(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int n : nums) freq.merge(n, 1, Integer::sum);

        List<Map.Entry<Integer, Integer>> entries = new ArrayList<>(freq.entrySet());
        entries.sort((a, b) -> b.getValue() - a.getValue()); // sort descending by frequency

        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = entries.get(i).getKey();
        }
        return result;
    }

    // ADVANCED: use a min-heap of size k -> O(n log k) time, better than sorting all n elements
    public int[] topKFrequentAdvanced(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int n : nums) freq.merge(n, 1, Integer::sum);

        // min-heap ordered by frequency; keep only top k at any time
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            minHeap.offer(new int[]{entry.getKey(), entry.getValue()});
            if (minHeap.size() > k) {
                minHeap.poll(); // remove least frequent so far
            }
        }

        int[] result = new int[k];
        for (int i = k - 1; i >= 0; i--) {
            result[i] = minHeap.poll()[0]; // poll gives smallest first, fill from the back
        }
        return result;
    }

    // OPTIMAL: bucket sort by frequency -> O(n) time, O(n) space (no comparison sorting needed)
    public int[] topKFrequentOptimal(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int n : nums) freq.merge(n, 1, Integer::sum);

        // bucket[i] holds all numbers that appear exactly i times
        // max possible frequency is nums.length, so bucket array size = length + 1
        @SuppressWarnings("unchecked")
        List<Integer>[] buckets = new List[nums.length + 1];
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            int frequency = entry.getValue();
            if (buckets[frequency] == null) buckets[frequency] = new ArrayList<>();
            buckets[frequency].add(entry.getKey());
        }

        int[] result = new int[k];
        int idx = 0;
        // walk buckets from highest frequency to lowest
        for (int freqLevel = buckets.length - 1; freqLevel >= 0 && idx < k; freqLevel--) {
            if (buckets[freqLevel] != null) {
                for (int num : buckets[freqLevel]) {
                    result[idx++] = num;
                    if (idx == k) break;
                }
            }
        }
        return result;
    }
}
