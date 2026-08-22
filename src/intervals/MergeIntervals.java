package intervals;

import java.util.*;

/**
 * 2. MERGE INTERVALS
 */
public class MergeIntervals {

    // BASIC: repeatedly scan for any overlapping pair and merge, restart scan each time -> O(n^3) time worst case
    public int[][] mergeBasic(int[][] intervals) {
        List<int[]> list = new ArrayList<>(Arrays.asList(intervals));
        boolean mergedAny = true;
        while (mergedAny) {
            mergedAny = false;
            outer:
            for (int i = 0; i < list.size(); i++) {
                for (int j = i + 1; j < list.size(); j++) {
                    if (overlaps(list.get(i), list.get(j))) {
                        int[] merged = {
                            Math.min(list.get(i)[0], list.get(j)[0]),
                            Math.max(list.get(i)[1], list.get(j)[1])
                        };
                        list.remove(j);
                        list.remove(i);
                        list.add(merged);
                        mergedAny = true;
                        break outer;
                    }
                }
            }
        }
        return list.toArray(new int[0][]);
    }
    
    private boolean overlaps(int[] a, int[] b) {
        return a[0] <= b[1] && b[0] <= a[1];
    }

    // ADVANCED: sort by start, merge in a single pass using an ArrayList -> O(n log n) time
    public int[][] mergeAdvanced(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        List<int[]> result = new ArrayList<>();
        for (int[] interval : intervals) {
            if (result.isEmpty() || result.get(result.size() - 1)[1] < interval[0]) {
                result.add(interval);
            } else {
                result.get(result.size() - 1)[1] = Math.max(result.get(result.size() - 1)[1], interval[1]);
            }
        }
        return result.toArray(new int[0][]);
    }

    // OPTIMAL: same sort + single pass, but merges in place using an output index -> O(n log n) time, minimal allocation
    public int[][] mergeOptimal(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        int[][] result = new int[intervals.length][2];
        int idx = -1;
        for (int[] interval : intervals) {
            if (idx == -1 || result[idx][1] < interval[0]) {
                result[++idx] = interval;
            } else {
                result[idx][1] = Math.max(result[idx][1], interval[1]);
            }
        }
        return Arrays.copyOf(result, idx + 1);
    }
}
