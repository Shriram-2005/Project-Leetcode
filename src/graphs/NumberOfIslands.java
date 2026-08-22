package graphs;

import java.util.*;

/**
 * 1. NUMBER OF ISLANDS
 */
public class NumberOfIslands {

    // BASIC: DFS with a separate visited matrix -> O(rows*cols) time, O(rows*cols) extra space
    public int numIslandsBasic(char[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        boolean[][] visited = new boolean[rows][cols];
        int count = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == '1' && !visited[r][c]) {
                    dfsIsland(grid, r, c, visited);
                    count++;
                }
            }
        }
        return count;
    }
    
    private void dfsIsland(char[][] grid, int r, int c, boolean[][] visited) {
        if (r < 0 || c < 0 || r >= grid.length || c >= grid[0].length) return;
        if (visited[r][c] || grid[r][c] == '0') return;
        visited[r][c] = true;
        dfsIsland(grid, r+1, c, visited);
        dfsIsland(grid, r-1, c, visited);
        dfsIsland(grid, r, c+1, visited);
        dfsIsland(grid, r, c-1, visited);
    }

    // ADVANCED: BFS marking cells in-place by sinking them (changing '1' to '0') -> O(rows*cols) time, O(1) extra space (visited)
    public int numIslandsAdvanced(char[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        int count = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == '1') {
                    bfsIsland(grid, r, c);
                    count++;
                }
            }
        }
        return count;
    }
    
    private void bfsIsland(char[][] grid, int startR, int startC) {
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{startR, startC});
        grid[startR][startC] = '0'; // sink immediately to avoid re-adding to queue
        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};
        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            for (int[] d : dirs) {
                int nr = curr[0] + d[0], nc = curr[1] + d[1];
                if (nr >= 0 && nc >= 0 && nr < grid.length && nc < grid[0].length && grid[nr][nc] == '1') {
                    grid[nr][nc] = '0';
                    queue.offer(new int[]{nr, nc});
                }
            }
        }
    }

    // OPTIMAL: DFS sinking cells in-place, no visited matrix and no queue overhead -> O(rows*cols) time, O(1) extra space
    public int numIslandsOptimal(char[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        int count = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == '1') {
                    sinkIsland(grid, r, c);
                    count++;
                }
            }
        }
        return count;
    }
    
    private void sinkIsland(char[][] grid, int r, int c) {
        if (r < 0 || c < 0 || r >= grid.length || c >= grid[0].length || grid[r][c] != '1') return;
        grid[r][c] = '0'; // mark as visited by sinking it, avoids extra memory
        sinkIsland(grid, r+1, c);
        sinkIsland(grid, r-1, c);
        sinkIsland(grid, r, c+1);
        sinkIsland(grid, r, c-1);
    }
}
