package advanced_graphs;

import java.util.*;

/**
 * 2. MIN COST TO CONNECT ALL POINTS (Minimum Spanning Tree)
 */
public class MinCostToConnectAllPoints {

    // BASIC: Prim's without a heap, scan all nodes for the minimum each time -> O(V^2) time
    public int minCostConnectPointsBasic(int[][] points) {
        int n = points.length;
        boolean[] inMST = new boolean[n];
        int[] minDist = new int[n];
        Arrays.fill(minDist, Integer.MAX_VALUE);
        minDist[0] = 0;
        int totalCost = 0;

        for (int i = 0; i < n; i++) {
            int u = -1;
            for (int j = 0; j < n; j++) {
                if (!inMST[j] && (u == -1 || minDist[j] < minDist[u])) u = j;
            }
            inMST[u] = true;
            totalCost += minDist[u];
            for (int v = 0; v < n; v++) {
                if (!inMST[v]) {
                    int d = manhattan(points[u], points[v]);
                    minDist[v] = Math.min(minDist[v], d);
                }
            }
        }
        return totalCost;
    }
    
    private int manhattan(int[] a, int[] b) {
        return Math.abs(a[0]-b[0]) + Math.abs(a[1]-b[1]);
    }

    // ADVANCED: Kruskal's algorithm with Union-Find, sorting all O(n^2) edges -> O(n^2 log n) time
    public int minCostConnectPointsAdvanced(int[][] points) {
        int n = points.length;
        List<int[]> edges = new ArrayList<>(); // [cost, u, v]
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                edges.add(new int[]{manhattan(points[i], points[j]), i, j});
            }
        }
        edges.sort((a, b) -> a[0] - b[0]);

        int[] parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
        int totalCost = 0, edgesUsed = 0;
        for (int[] edge : edges) {
            if (edgesUsed == n - 1) break;
            int u = find(parent, edge[1]), v = find(parent, edge[2]);
            if (u != v) {
                parent[u] = v;
                totalCost += edge[0];
                edgesUsed++;
            }
        }
        return totalCost;
    }
    
    private int find(int[] parent, int x) {
        if (parent[x] != x) parent[x] = find(parent, parent[x]); // path compression
        return parent[x];
    }

    // OPTIMAL: Prim's algorithm with a min-heap -> O(n^2 log n) worst case but typically faster in practice, O(n) space
    public int minCostConnectPointsOptimal(int[][] points) {
        int n = points.length;
        boolean[] inMST = new boolean[n];
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[0] - b[0]); // [cost, node]
        minHeap.offer(new int[]{0, 0});
        int totalCost = 0, nodesAdded = 0;

        while (nodesAdded < n) {
            int[] curr = minHeap.poll();
            int cost = curr[0], u = curr[1];
            if (inMST[u]) continue; // already connected, skip stale heap entry
            inMST[u] = true;
            totalCost += cost;
            nodesAdded++;
            for (int v = 0; v < n; v++) {
                if (!inMST[v]) {
                    minHeap.offer(new int[]{manhattan(points[u], points[v]), v});
                }
            }
        }
        return totalCost;
    }
}
