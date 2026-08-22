package intervals;

import java.util.*;

/**
 * 6. MINIMUM INTERVAL TO INCLUDE EACH QUERY
 * For each query, find the size of the smallest interval that contains it (-1 if none).
 */
public class MinimumIntervalToIncludeEachQuery {

    // BASIC: for each query, scan all intervals to find the smallest containing one -> O(q * n) time
    public int[] minIntervalBasic(int[][] intervals, int[] queries) {
        int[] result = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int q = queries[i];
            int best = -1;
            for (int[] interval : intervals) {
                if (interval[0] <= q && q <= interval[1]) {
                    int size = interval[1] - interval[0] + 1;
                    if (best == -1 || size < best) best = size;
                }
            }
            result[i] = best;
        }
        return result;
    }

    // ADVANCED: sort intervals by start, sort queries but keep original indices, use a min-heap of (size, end) -> O((n+q) log n) time
    public int[] minIntervalAdvanced(int[][] intervals, int[] queries) {
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        Integer[] queryOrder = new Integer[queries.length];
        for (int i = 0; i < queries.length; i++) queryOrder[i] = i;
        Arrays.sort(queryOrder, (a, b) -> queries[a] - queries[b]);

        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[0] - b[0]); // [size, end]
        int[] result = new int[queries.length];
        int idx = 0;

        for (int qi : queryOrder) {
            int q = queries[qi];
            // add all intervals that could now contain this query (start <= q)
            while (idx < intervals.length && intervals[idx][0] <= q) {
                int size = intervals[idx][1] - intervals[idx][0] + 1;
                minHeap.offer(new int[]{size, intervals[idx][1]});
                idx++;
            }
            // remove intervals from heap top that have already ended before this query
            while (!minHeap.isEmpty() && minHeap.peek()[1] < q) {
                minHeap.poll();
            }
            result[qi] = minHeap.isEmpty() ? -1 : minHeap.peek()[0];
        }
        return result;
    }

    // OPTIMAL: same sorted + min-heap sweep, but with cleaner lazy removal and pre-sized structures -> O((n+q) log n) time, O(n+q) space
    public int[] minIntervalOptimal(int[][] intervals, int[] queries) {
        int n = intervals.length, q = queries.length;
        int[][] sortedIntervals = intervals.clone();
        Arrays.sort(sortedIntervals, (a, b) -> a[0] - b[0]);

        Integer[] sortedQueryIdx = new Integer[q];
        for (int i = 0; i < q; i++) sortedQueryIdx[i] = i;
        Arrays.sort(sortedQueryIdx, (a, b) -> Integer.compare(queries[a], queries[b]));

        int[] result = new int[q];
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[0] - b[0]); // [size, end]
        int intervalPtr = 0;

        for (int qIdx : sortedQueryIdx) {
            int query = queries[qIdx];
            // admit every interval whose start is now <= query (they've become "eligible")
            while (intervalPtr < n && sortedIntervals[intervalPtr][0] <= query) {
                int[] interval = sortedIntervals[intervalPtr];
                minHeap.offer(new int[]{interval[1] - interval[0] + 1, interval[1]});
                intervalPtr++;
            }
            // lazily discard intervals whose end is already behind the current query
            while (!minHeap.isEmpty() && minHeap.peek()[1] < query) {
                minHeap.poll();
            }
            result[qIdx] = minHeap.isEmpty() ? -1 : minHeap.peek()[0];
        }
        return result;
    }
}
