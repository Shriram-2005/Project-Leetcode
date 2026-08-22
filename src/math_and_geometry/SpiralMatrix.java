package math_and_geometry;

import java.util.*;

/**
 * 2. SPIRAL MATRIX - return all elements in spiral order
 */
public class SpiralMatrix {

    // BASIC: simulate movement with a direction vector and a visited matrix -> O(rows*cols) time, O(rows*cols) space
    public List<Integer> spiralOrderBasic(int[][] matrix) {
        int rows = matrix.length, cols = matrix[0].length;
        boolean[][] visited = new boolean[rows][cols];
        int[][] dirs = {{0,1},{1,0},{0,-1},{-1,0}}; // right, down, left, up
        List<Integer> result = new ArrayList<>();
        int r = 0, c = 0, dirIdx = 0;

        for (int i = 0; i < rows * cols; i++) {
            result.add(matrix[r][c]);
            visited[r][c] = true;
            int nr = r + dirs[dirIdx][0], nc = c + dirs[dirIdx][1];
            if (nr < 0 || nc < 0 || nr >= rows || nc >= cols || visited[nr][nc]) {
                dirIdx = (dirIdx + 1) % 4; // turn to next direction
                nr = r + dirs[dirIdx][0];
                nc = c + dirs[dirIdx][1];
            }
            r = nr; c = nc;
        }
        return result;
    }

    // ADVANCED: boundary-shrinking approach with four pointers (top/bottom/left/right) -> O(rows*cols) time, O(1) extra space
    public List<Integer> spiralOrderAdvanced(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        int top = 0, bottom = matrix.length - 1;
        int left = 0, right = matrix[0].length - 1;

        while (top <= bottom && left <= right) {
            for (int c = left; c <= right; c++) result.add(matrix[top][c]);
            top++;
            for (int r = top; r <= bottom; r++) result.add(matrix[r][right]);
            right--;
            if (top <= bottom) {
                for (int c = right; c >= left; c--) result.add(matrix[bottom][c]);
                bottom--;
            }
            if (left <= right) {
                for (int r = bottom; r >= top; r--) result.add(matrix[r][left]);
                left++;
            }
        }
        return result;
    }

    // OPTIMAL: same four-pointer boundary technique; this already IS the standard optimal solution -> O(rows*cols) time, O(1) space
    // shown here with a minor optimization: pre-sized ArrayList to avoid resizing overhead
    public List<Integer> spiralOrderOptimal(int[][] matrix) {
        int rows = matrix.length, cols = matrix[0].length;
        List<Integer> result = new ArrayList<>(rows * cols); // pre-size to avoid dynamic resizing
        int top = 0, bottom = rows - 1, left = 0, right = cols - 1;

        while (top <= bottom && left <= right) {
            for (int c = left; c <= right; c++) result.add(matrix[top][c]);
            top++;
            for (int r = top; r <= bottom; r++) result.add(matrix[r][right]);
            right--;
            if (top <= bottom) {
                for (int c = right; c >= left; c--) result.add(matrix[bottom][c]);
                bottom--;
            }
            if (left <= right) {
                for (int r = bottom; r >= top; r--) result.add(matrix[r][left]);
                left++;
            }
        }
        return result;
    }
}
