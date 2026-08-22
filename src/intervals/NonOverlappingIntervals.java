package intervals;

import java.util.*;

/**
 * 3. NON-OVERLAPPING INTERVALS - min removals to make intervals non-overlapping
 */
public class NonOverlappingIntervals {

    // BASIC: sort by start, greedily check overlaps but track removals naively re-scanning -> O(n^2) time
    public int eraseOverlapIntervalsBasic(int[][] intervals) {
        if (intervals.length == 0) return 0;
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        List<int[]> kept = new ArrayList<>();
        kept.add(intervals[0]);
        int removed = 0;
        for (int i = 1; i < intervals.length; i++) {
            int[] last = kept.get(kept.size() - 1);
            if (intervals[i][0] < last[1]) {
                // overlap: remove whichever has the larger end (keep the one ending sooner)
                if (intervals[i][1] < last[1]) {
                    kept.set(kept.size() - 1, intervals[i]);
                }
                removed++;
            } else {
                kept.add(intervals[i]);
            }
        }
        return removed;
    }

    // ADVANCED: sort by end time, greedily keep intervals that don't overlap with last kept -> O(n log n) time
    public int eraseOverlapIntervalsAdvanced(int[][] intervals) {
        if (intervals.length == 0) return 0;
        Arrays.sort(intervals, (a, b) -> a[1] - b[1]); // sort by END time, the standard greedy interval scheduling trick
        int count = 1;
        int lastEnd = intervals[0][1];
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] >= lastEnd) {
                count++;
                lastEnd = intervals[i][1];
            }
        }
        return intervals.length - count; // total minus the max non-overlapping set we could keep
    }

    // OPTIMAL: same end-time greedy sort, streamlined without extra "kept count" bookkeeping -> O(n log n) time, O(1) extra space
    public int eraseOverlapIntervalsOptimal(int[][] intervals) {
        if (intervals.length == 0) return 0;
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));

        int removals = 0;
        int prevEnd = intervals[0][1];
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] < prevEnd) {
                removals++; // overlaps: must remove this one (it has a later or equal end since sorted)
            } else {
                prevEnd = intervals[i][1]; // no overlap, this becomes the new reference end
            }
        }
        return removals;
    }
}
