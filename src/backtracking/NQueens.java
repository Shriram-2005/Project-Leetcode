package backtracking;

import java.util.*;

/**
 * 5. N-QUEENS - place n queens on n x n board so none attack each other
 */
public class NQueens {

    // BASIC: backtracking, checking the entire board for conflicts on every placement -> O(n! * n) time
    public List<List<String>> solveNQueensBasic(int n) {
        List<List<String>> result = new ArrayList<>();
        int[][] board = new int[n][n];
        backtrackQueensBasic(board, 0, n, result);
        return result;
    }
    
    private void backtrackQueensBasic(int[][] board, int row, int n, List<List<String>> result) {
        if (row == n) {
            result.add(buildBoard(board, n));
            return;
        }
        for (int col = 0; col < n; col++) {
            if (isSafeBasic(board, row, col, n)) {
                board[row][col] = 1;
                backtrackQueensBasic(board, row + 1, n, result);
                board[row][col] = 0;
            }
        }
    }
    
    private boolean isSafeBasic(int[][] board, int row, int col, int n) {
        for (int i = 0; i < row; i++) {
            if (board[i][col] == 1) return false; // same column
            int diff = row - i;
            if (col - diff >= 0 && board[i][col - diff] == 1) return false; // upper-left diagonal
            if (col + diff < n && board[i][col + diff] == 1) return false; // upper-right diagonal
        }
        return true;
    }
    
    private List<String> buildBoard(int[][] board, int n) {
        List<String> rows = new ArrayList<>();
        for (int[] row : board) {
            StringBuilder sb = new StringBuilder();
            for (int cell : row) sb.append(cell == 1 ? 'Q' : '.');
            rows.add(sb.toString());
        }
        return rows;
    }

    // ADVANCED: backtracking with HashSets tracking used columns/diagonals -> O(n!) time, avoids full board scan
    public List<List<String>> solveNQueensAdvanced(int n) {
        List<List<String>> result = new ArrayList<>();
        Set<Integer> cols = new HashSet<>();
        Set<Integer> diag1 = new HashSet<>(); // row - col
        Set<Integer> diag2 = new HashSet<>(); // row + col
        int[] queenCols = new int[n]; // queenCols[row] = column of queen in that row
        backtrackQueensAdvanced(0, n, cols, diag1, diag2, queenCols, result);
        return result;
    }
    
    private void backtrackQueensAdvanced(int row, int n, Set<Integer> cols, Set<Integer> diag1,
                                          Set<Integer> diag2, int[] queenCols, List<List<String>> result) {
        if (row == n) {
            List<String> board = new ArrayList<>();
            for (int r = 0; r < n; r++) {
                char[] rowChars = new char[n];
                Arrays.fill(rowChars, '.');
                rowChars[queenCols[r]] = 'Q';
                board.add(new String(rowChars));
            }
            result.add(board);
            return;
        }
        for (int col = 0; col < n; col++) {
            int d1 = row - col, d2 = row + col;
            if (cols.contains(col) || diag1.contains(d1) || diag2.contains(d2)) continue;

            cols.add(col); diag1.add(d1); diag2.add(d2);
            queenCols[row] = col;
            backtrackQueensAdvanced(row + 1, n, cols, diag1, diag2, queenCols, result);
            cols.remove(col); diag1.remove(d1); diag2.remove(d2);
        }
    }

    // OPTIMAL: backtracking using bitmasks for columns/diagonals -> O(n!) time but much faster constant factor
    public List<List<String>> solveNQueensOptimal(int n) {
        List<List<String>> result = new ArrayList<>();
        int[] queenCols = new int[n];
        backtrackQueensBitmask(0, n, 0, 0, 0, queenCols, result);
        return result;
    }
    
    private void backtrackQueensBitmask(int row, int n, int cols, int diag1, int diag2,
                                         int[] queenCols, List<List<String>> result) {
        if (row == n) {
            List<String> board = new ArrayList<>();
            for (int r = 0; r < n; r++) {
                char[] rowChars = new char[n];
                Arrays.fill(rowChars, '.');
                rowChars[queenCols[r]] = 'Q';
                board.add(new String(rowChars));
            }
            result.add(board);
            return;
        }
        // availablePositions has a 1 bit for every column NOT under attack
        int availablePositions = (~(cols | diag1 | diag2)) & ((1 << n) - 1);
        while (availablePositions != 0) {
            int bit = availablePositions & (-availablePositions); // isolate lowest set bit
            int col = Integer.bitCount(bit - 1); // convert bit position to column index
            availablePositions -= bit; // remove this bit from consideration

            queenCols[row] = col;
            backtrackQueensBitmask(row + 1, n,
                cols | bit,
                (diag1 | bit) << 1,
                (diag2 | bit) >> 1,
                queenCols, result);
        }
    }
}
