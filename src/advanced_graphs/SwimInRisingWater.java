package advanced_graphs;

import java.util.*;

/**
 * 4. SWIM IN RISING WATER - min time to swim from top-left to bottom-right
 */
public class SwimInRisingWater {

    // BASIC: binary search on time + BFS/DFS feasibility check -> O(rows*cols * log(maxHeight)) time
    public int swimInWaterBasic(int[][] grid) {
        int n = grid.length;
        int lo = grid[0][0], hi = n * n - 1;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (canReachAtTime(grid, mid)) hi = mid;
            else lo = mid + 1;
        }
        return lo;
    }
    
    private boolean canReachAtTime(int[][] grid, int time) {
        int n = grid.length;
        boolean[][] visited = new boolean[n][n];
        return dfsSwim(grid, 0, 0, time, visited);
    }
    
    private boolean dfsSwim(int[][] grid, int r, int c, int time, boolean[][] visited) {
        int n = grid.length;
        if (r < 0 || c < 0 || r >= n || c >= n || visited[r][c] || grid[r][c] > time) return false;
        if (r == n - 1 && c == n - 1) return true;
        visited[r][c] = true;
        return dfsSwim(grid, r+1, c, time, visited) || dfsSwim(grid, r-1, c, time, visited)
            || dfsSwim(grid, r, c+1, time, visited) || dfsSwim(grid, r, c-1, time, visited);
    }

    // ADVANCED: Dijkstra-like approach with a min-heap tracking max elevation seen along the path -> O(n^2 log n) time
    public int swimInWaterAdvanced(int[][] grid) {
        int n = grid.length;
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[0] - b[0]); // [maxElevationSoFar, r, c]
        boolean[][] visited = new boolean[n][n];
        minHeap.offer(new int[]{grid[0][0], 0, 0});
        visited[0][0] = true;
        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};

        while (!minHeap.isEmpty()) {
            int[] curr = minHeap.poll();
            int elevation = curr[0], r = curr[1], c = curr[2];
            if (r == n - 1 && c == n - 1) return elevation;
            for (int[] d : dirs) {
                int nr = r + d[0], nc = c + d[1];
                if (nr >= 0 && nc >= 0 && nr < n && nc < n && !visited[nr][nc]) {
                    visited[nr][nc] = true;
                    minHeap.offer(new int[]{Math.max(elevation, grid[nr][nc]), nr, nc});
                }
            }
        }
        return -1;
    }

    // OPTIMAL: same Dijkstra-like min-heap approach; this IS the optimal known method for this problem -> O(n^2 log n)
    public int swimInWaterOptimal(int[][] grid) {
        int n = grid.length;
        boolean[][] visited = new boolean[n][n];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        pq.offer(new int[]{grid[0][0], 0, 0});
        visited[0][0] = true;
        int[][] dirs = {{0,1},{0,-1},{1,0},{-1,0}};
        int ans = 0;

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            ans = Math.max(ans, curr[0]); // track the highest elevation we've been forced to cross
            if (curr[1] == n - 1 && curr[2] == n - 1) return ans;
            for (int[] d : dirs) {
                int nr = curr[1] + d[0], nc = curr[2] + d[1];
                if (nr >= 0 && nr < n && nc >= 0 && nc < n && !visited[nr][nc]) {
                    visited[nr][nc] = true;
                    pq.offer(new int[]{grid[nr][nc], nr, nc});
                }
            }
        }
        return ans;
    }
}
