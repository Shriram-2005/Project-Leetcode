package math_and_geometry;

import java.util.*;

/**
 * 3. SET MATRIX ZEROES - if an element is 0, set its entire row and column to 0
 */
public class SetMatrixZeroes {

    // BASIC: copy original matrix, scan copy for zeroes, apply to original -> O(rows*cols) time, O(rows*cols) space
    public void setZeroesBasic(int[][] matrix) {
        int rows = matrix.length, cols = matrix[0].length;
        int[][] original = new int[rows][cols];
        for (int r = 0; r < rows; r++) original[r] = matrix[r].clone();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (original[r][c] == 0) {
                    for (int i = 0; i < cols; i++) matrix[r][i] = 0;
                    for (int i = 0; i < rows; i++) matrix[i][c] = 0;
                }
            }
        }
    }

    // ADVANCED: use two HashSets to track which rows/columns need zeroing -> O(rows*cols) time, O(rows+cols) space
    public void setZeroesAdvanced(int[][] matrix) {
        int rows = matrix.length, cols = matrix[0].length;
        Set<Integer> zeroRows = new HashSet<>();
        Set<Integer> zeroCols = new HashSet<>();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (matrix[r][c] == 0) {
                    zeroRows.add(r);
                    zeroCols.add(c);
                }
            }
        }
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (zeroRows.contains(r) || zeroCols.contains(c)) matrix[r][c] = 0;
            }
        }
    }

    // OPTIMAL: use the first row and first column of the matrix itself as marker storage -> O(rows*cols) time, O(1) extra space
    public void setZeroesOptimal(int[][] matrix) {
        int rows = matrix.length, cols = matrix[0].length;
        boolean firstRowHasZero = false, firstColHasZero = false;

        for (int c = 0; c < cols; c++) if (matrix[0][c] == 0) firstRowHasZero = true;
        for (int r = 0; r < rows; r++) if (matrix[r][0] == 0) firstColHasZero = true;

        // use first row/col as markers for the rest of the matrix
        for (int r = 1; r < rows; r++) {
            for (int c = 1; c < cols; c++) {
                if (matrix[r][c] == 0) {
                    matrix[r][0] = 0;
                    matrix[0][c] = 0;
                }
            }
        }

        // zero out cells based on markers (skip first row/col for now)
        for (int r = 1; r < rows; r++) {
            for (int c = 1; c < cols; c++) {
                if (matrix[r][0] == 0 || matrix[0][c] == 0) matrix[r][c] = 0;
            }
        }

        // finally handle first row/col themselves based on the flags captured at the start
        if (firstRowHasZero) Arrays.fill(matrix[0], 0);
        if (firstColHasZero) {
            for (int r = 0; r < rows; r++) matrix[r][0] = 0;
        }
    }
}
