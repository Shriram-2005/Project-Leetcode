package intervals;

import java.util.*;

/**
 * 1. INSERT INTERVAL - insert a new interval into sorted non-overlapping intervals, merging as needed
 */
public class InsertInterval {

    // BASIC: add new interval to list, sort all, merge like "Merge Intervals" -> O(n log n) time
    public int[][] insertBasic(int[][] intervals, int[] newInterval) {
        List<int[]> all = new ArrayList<>(Arrays.asList(intervals));
        all.add(newInterval);
        all.sort((a, b) -> a[0] - b[0]);

        List<int[]> merged = new ArrayList<>();
        for (int[] curr : all) {
            if (merged.isEmpty() || merged.get(merged.size() - 1)[1] < curr[0]) {
                merged.add(curr);
            } else {
                merged.get(merged.size() - 1)[1] = Math.max(merged.get(merged.size() - 1)[1], curr[1]);
            }
        }
        return merged.toArray(new int[0][]);
    }

    // ADVANCED: linear scan splitting into "before", "overlapping", "after" phases, but rebuilds merged bounds imperatively
    public int[][] insertAdvanced(int[][] intervals, int[] newInterval) {
        List<int[]> result = new ArrayList<>();
        int i = 0, n = intervals.length;

        while (i < n && intervals[i][1] < newInterval[0]) {
            result.add(intervals[i]); // entirely before newInterval
            i++;
        }

        int mergedStart = newInterval[0], mergedEnd = newInterval[1];
        while (i < n && intervals[i][0] <= newInterval[1]) {
            mergedStart = Math.min(mergedStart, intervals[i][0]);
            mergedEnd = Math.max(mergedEnd, intervals[i][1]);
            i++;
        }
        result.add(new int[]{mergedStart, mergedEnd});

        while (i < n) {
            result.add(intervals[i]); // entirely after newInterval
            i++;
        }
        return result.toArray(new int[0][]);
    }

    // OPTIMAL: same single-pass three-phase approach, cleaner overlap condition -> O(n) time, O(n) space (no sorting needed!)
    public int[][] insertOptimal(int[][] intervals, int[] newInterval) {
        List<int[]> result = new ArrayList<>();
        int i = 0, n = intervals.length;

        // phase 1: all intervals ending before newInterval starts
        while (i < n && intervals[i][1] < newInterval[0]) {
            result.add(intervals[i++]);
        }

        // phase 2: merge all overlapping intervals into newInterval
        while (i < n && intervals[i][0] <= newInterval[1]) {
            newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
            newInterval[1] = Math.max(newInterval[1], intervals[i][1]);
            i++;
        }
        result.add(newInterval);

        // phase 3: all remaining intervals starting after newInterval ends
        while (i < n) {
            result.add(intervals[i++]);
        }
        return result.toArray(new int[0][]);
    }
}
