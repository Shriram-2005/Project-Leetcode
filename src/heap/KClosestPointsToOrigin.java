package heap;

import java.util.*;

/**
 * 2. K CLOSEST POINTS TO ORIGIN
 */
public class KClosestPointsToOrigin {

    // BASIC: sort all points by distance -> O(n log n) time
    public int[][] kClosestBasic(int[][] points, int k) {
        int[][] sorted = points.clone();
        Arrays.sort(sorted, (a, b) -> (a[0]*a[0]+a[1]*a[1]) - (b[0]*b[0]+b[1]*b[1]));
        return Arrays.copyOfRange(sorted, 0, k);
    }

    // ADVANCED: max-heap of size k, keep the k smallest distances seen -> O(n log k) time
    public int[][] kClosestAdvanced(int[][] points, int k) {
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>(
            (a, b) -> (b[0]*b[0]+b[1]*b[1]) - (a[0]*a[0]+a[1]*a[1]) // max-heap by distance
        );
        for (int[] p : points) {
            maxHeap.offer(p);
            if (maxHeap.size() > k) maxHeap.poll(); // remove the farthest point so far
        }
        return maxHeap.toArray(new int[0][]);
    }

    // OPTIMAL: Quickselect by distance -> O(n) average time, O(1) extra space
    public int[][] kClosestOptimal(int[][] points, int k) {
        quickSelectPoints(points, 0, points.length - 1, k);
        return Arrays.copyOfRange(points, 0, k);
    }
    
    private void quickSelectPoints(int[][] points, int lo, int hi, int k) {
        if (lo >= hi) return;
        int pivotDist = dist(points[hi]);
        int p = lo;
        for (int i = lo; i < hi; i++) {
            if (dist(points[i]) <= pivotDist) {
                int[] temp = points[i]; points[i] = points[p]; points[p] = temp;
                p++;
            }
        }
        int[] temp = points[p]; points[p] = points[hi]; points[hi] = temp;

        if (p == k) return;
        else if (p < k) quickSelectPoints(points, p + 1, hi, k);
        else quickSelectPoints(points, lo, p - 1, k);
    }
    
    private int dist(int[] point) { 
        return point[0]*point[0] + point[1]*point[1]; 
    }
}
