package graphs;

import java.util.*;

/**
 * 3. PACIFIC ATLANTIC WATER FLOW
 */
public class PacificAtlanticWaterFlow {

    // BASIC: for every cell, DFS to check if it can reach both oceans -> O(rows^2 * cols^2) time (very slow)
    public List<List<Integer>> pacificAtlanticBasic(int[][] heights) {
        int rows = heights.length, cols = heights[0].length;
        List<List<Integer>> result = new ArrayList<>();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (canReach(heights, r, c, true) && canReach(heights, r, c, false)) {
                    result.add(Arrays.asList(r, c));
                }
            }
        }
        return result;
    }
    
    private boolean canReach(int[][] heights, int r, int c, boolean pacific) {
        int rows = heights.length, cols = heights[0].length;
        boolean[][] visited = new boolean[rows][cols];
        return dfsReach(heights, r, c, visited, pacific);
    }
    
    private boolean dfsReach(int[][] heights, int r, int c, boolean[][] visited, boolean pacific) {
        int rows = heights.length, cols = heights[0].length;
        if (pacific && (r == 0 || c == 0)) return true;
        if (!pacific && (r == rows - 1 || c == cols - 1)) return true;
        visited[r][c] = true;
        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};
        for (int[] d : dirs) {
            int nr = r + d[0], nc = c + d[1];
            if (nr >= 0 && nc >= 0 && nr < rows && nc < cols && !visited[nr][nc] && heights[nr][nc] <= heights[r][c]) {
                if (dfsReach(heights, nr, nc, visited, pacific)) return true;
            }
        }
        return false;
    }

    // ADVANCED: BFS from each ocean's border cells simultaneously, water flows "uphill" from ocean -> O(rows*cols) time
    public List<List<Integer>> pacificAtlanticAdvanced(int[][] heights) {
        int rows = heights.length, cols = heights[0].length;
        boolean[][] pacificReach = new boolean[rows][cols];
        boolean[][] atlanticReach = new boolean[rows][cols];

        Queue<int[]> pacificQueue = new LinkedList<>();
        Queue<int[]> atlanticQueue = new LinkedList<>();
        for (int r = 0; r < rows; r++) {
            pacificQueue.offer(new int[]{r, 0}); pacificReach[r][0] = true;
            atlanticQueue.offer(new int[]{r, cols - 1}); atlanticReach[r][cols - 1] = true;
        }
        for (int c = 0; c < cols; c++) {
            pacificQueue.offer(new int[]{0, c}); pacificReach[0][c] = true;
            atlanticQueue.offer(new int[]{rows - 1, c}); atlanticReach[rows - 1][c] = true;
        }

        bfsFlow(heights, pacificQueue, pacificReach);
        bfsFlow(heights, atlanticQueue, atlanticReach);

        List<List<Integer>> result = new ArrayList<>();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (pacificReach[r][c] && atlanticReach[r][c]) result.add(Arrays.asList(r, c));
            }
        }
        return result;
    }
    
    private void bfsFlow(int[][] heights, Queue<int[]> queue, boolean[][] reach) {
        int rows = heights.length, cols = heights[0].length;
        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};
        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            for (int[] d : dirs) {
                int nr = curr[0] + d[0], nc = curr[1] + d[1];
                // moving from ocean inward: next cell height must be >= current (water flows downhill TO ocean)
                if (nr >= 0 && nc >= 0 && nr < rows && nc < cols && !reach[nr][nc]
                        && heights[nr][nc] >= heights[curr[0]][curr[1]]) {
                    reach[nr][nc] = true;
                    queue.offer(new int[]{nr, nc});
                }
            }
        }
    }

    // OPTIMAL: DFS from ocean borders (same idea as advanced, recursion instead of BFS queue) -> O(rows*cols) time, cleaner code
    public List<List<Integer>> pacificAtlanticOptimal(int[][] heights) {
        int rows = heights.length, cols = heights[0].length;
        boolean[][] pacificReach = new boolean[rows][cols];
        boolean[][] atlanticReach = new boolean[rows][cols];

        for (int r = 0; r < rows; r++) {
            dfsFlow(heights, r, 0, pacificReach);
            dfsFlow(heights, r, cols - 1, atlanticReach);
        }
        for (int c = 0; c < cols; c++) {
            dfsFlow(heights, 0, c, pacificReach);
            dfsFlow(heights, rows - 1, c, atlanticReach);
        }

        List<List<Integer>> result = new ArrayList<>();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (pacificReach[r][c] && atlanticReach[r][c]) result.add(Arrays.asList(r, c));
            }
        }
        return result;
    }
    
    private void dfsFlow(int[][] heights, int r, int c, boolean[][] reach) {
        reach[r][c] = true;
        int rows = heights.length, cols = heights[0].length;
        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};
        for (int[] d : dirs) {
            int nr = r + d[0], nc = c + d[1];
            if (nr >= 0 && nc >= 0 && nr < rows && nc < cols && !reach[nr][nc]
                    && heights[nr][nc] >= heights[r][c]) {
                dfsFlow(heights, nr, nc, reach);
            }
        }
    }
}
