package backtracking;

import java.util.*;

/**
 * 4. WORD SEARCH - does the word exist in the grid via adjacent cells?
 */
public class WordSearch {

    // BASIC: DFS with a separate visited boolean matrix (extra memory) -> O(rows*cols*4^L) time
    public boolean existBasic(char[][] board, String word) {
        int rows = board.length, cols = board[0].length;
        boolean[][] visited = new boolean[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (dfsWordBasic(board, word, r, c, 0, visited)) return true;
            }
        }
        return false;
    }
    
    private boolean dfsWordBasic(char[][] board, String word, int r, int c, int idx, boolean[][] visited) {
        if (idx == word.length()) return true;
        if (r < 0 || c < 0 || r >= board.length || c >= board[0].length) return false;
        if (visited[r][c] || board[r][c] != word.charAt(idx)) return false;

        visited[r][c] = true;
        boolean found = dfsWordBasic(board, word, r+1, c, idx+1, visited)
                     || dfsWordBasic(board, word, r-1, c, idx+1, visited)
                     || dfsWordBasic(board, word, r, c+1, idx+1, visited)
                     || dfsWordBasic(board, word, r, c-1, idx+1, visited);
        visited[r][c] = false;
        return found;
    }

    // ADVANCED: DFS marking visited cells in-place with a sentinel char, restoring after -> saves the visited matrix
    public boolean existAdvanced(char[][] board, String word) {
        int rows = board.length, cols = board[0].length;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (dfsWordAdvanced(board, word, r, c, 0)) return true;
            }
        }
        return false;
    }
    
    private boolean dfsWordAdvanced(char[][] board, String word, int r, int c, int idx) {
        if (idx == word.length()) return true;
        if (r < 0 || c < 0 || r >= board.length || c >= board[0].length) return false;
        if (board[r][c] != word.charAt(idx)) return false;

        char temp = board[r][c];
        board[r][c] = '#'; // mark visited in place, avoids allocating a visited matrix
        boolean found = dfsWordAdvanced(board, word, r+1, c, idx+1)
                     || dfsWordAdvanced(board, word, r-1, c, idx+1)
                     || dfsWordAdvanced(board, word, r, c+1, idx+1)
                     || dfsWordAdvanced(board, word, r, c-1, idx+1);
        board[r][c] = temp; // restore for other search paths
        return found;
    }

    // OPTIMAL: same in-place marking DFS + early pruning by checking char frequency vs board first -> avoids wasted searches
    public boolean existOptimal(char[][] board, String word) {
        // quick pruning: if board doesn't have enough of each letter the word needs, fail fast
        Map<Character, Integer> boardFreq = new HashMap<>();
        for (char[] row : board) for (char c : row) boardFreq.merge(c, 1, Integer::sum);
        Map<Character, Integer> wordFreq = new HashMap<>();
        for (char c : word.toCharArray()) wordFreq.merge(c, 1, Integer::sum);
        for (Map.Entry<Character, Integer> e : wordFreq.entrySet()) {
            if (boardFreq.getOrDefault(e.getKey(), 0) < e.getValue()) return false; // impossible, skip search entirely
        }

        int rows = board.length, cols = board[0].length;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (dfsWordAdvanced(board, word, r, c, 0)) return true;
            }
        }
        return false;
    }
}
