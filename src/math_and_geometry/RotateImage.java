package math_and_geometry;

import java.util.*;

/**
 * 1. ROTATE IMAGE - rotate n x n matrix 90 degrees clockwise, in place
 */
public class RotateImage {

    // BASIC: build a brand new rotated matrix, then copy back -> O(n^2) time, O(n^2) extra space
    public void rotateBasic(int[][] matrix) {
        int n = matrix.length;
        int[][] rotated = new int[n][n];
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                rotated[c][n - 1 - r] = matrix[r][c]; // formula for 90-degree clockwise rotation
            }
        }
        for (int r = 0; r < n; r++) {
            System.arraycopy(rotated[r], 0, matrix[r], 0, n);
        }
    }

    // ADVANCED: rotate layer by layer, four-way swap but with extra temp array per layer -> O(n^2) time, O(n) space
    public void rotateAdvanced(int[][] matrix) {
        int n = matrix.length;
        for (int layer = 0; layer < n / 2; layer++) {
            int first = layer, last = n - 1 - layer;
            int[] topRow = Arrays.copyOfRange(matrix[first], first, last + 1);
            for (int i = first; i < last; i++) {
                int offset = i - first;
                matrix[first][i] = matrix[last - offset][first];       // left -> top
                matrix[last - offset][first] = matrix[last][last - offset]; // bottom -> left
                matrix[last][last - offset] = matrix[i][last];         // right -> bottom
                matrix[i][last] = topRow[offset];                      // saved top -> right
            }
        }
    }

    // OPTIMAL: transpose the matrix, then reverse each row -> O(n^2) time, O(1) extra space, cleanest in-place method
    public void rotateOptimal(int[][] matrix) {
        int n = matrix.length;
        // step 1: transpose (swap matrix[i][j] with matrix[j][i])
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
        // step 2: reverse each row
        for (int i = 0; i < n; i++) {
            int left = 0, right = n - 1;
            while (left < right) {
                int temp = matrix[i][left];
                matrix[i][left] = matrix[i][right];
                matrix[i][right] = temp;
                left++;
                right--;
            }
        }
    }
}
