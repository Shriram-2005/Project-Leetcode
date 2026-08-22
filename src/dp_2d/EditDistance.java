package dp_2d;

/**
 * 3. EDIT DISTANCE - min operations (insert/delete/replace) to convert word1 to word2
 */
public class EditDistance {

    // BASIC: plain recursion -> O(3^(m+n)) time
    public int minDistanceBasic(String word1, String word2) {
        return editDistBasicHelper(word1, word2, 0, 0);
    }
    
    private int editDistBasicHelper(String a, String b, int i, int j) {
        if (i == a.length()) return b.length() - j;
        if (j == b.length()) return a.length() - i;
        if (a.charAt(i) == b.charAt(j)) return editDistBasicHelper(a, b, i + 1, j + 1);
        int insert = editDistBasicHelper(a, b, i, j + 1);
        int delete = editDistBasicHelper(a, b, i + 1, j);
        int replace = editDistBasicHelper(a, b, i + 1, j + 1);
        return 1 + Math.min(insert, Math.min(delete, replace));
    }

    // ADVANCED: top-down memoization -> O(m*n) time, O(m*n) space
    public int minDistanceAdvanced(String word1, String word2) {
        Integer[][] memo = new Integer[word1.length() + 1][word2.length() + 1];
        return editDistAdvancedHelper(word1, word2, 0, 0, memo);
    }
    
    private int editDistAdvancedHelper(String a, String b, int i, int j, Integer[][] memo) {
        if (i == a.length()) return b.length() - j;
        if (j == b.length()) return a.length() - i;
        if (memo[i][j] != null) return memo[i][j];
        if (a.charAt(i) == b.charAt(j)) return memo[i][j] = editDistAdvancedHelper(a, b, i + 1, j + 1, memo);
        int insert = editDistAdvancedHelper(a, b, i, j + 1, memo);
        int delete = editDistAdvancedHelper(a, b, i + 1, j, memo);
        int replace = editDistAdvancedHelper(a, b, i + 1, j + 1, memo);
        return memo[i][j] = 1 + Math.min(insert, Math.min(delete, replace));
    }

    // OPTIMAL: bottom-up DP table -> O(m*n) time, O(m*n) space, no recursion overhead
    public int minDistanceOptimal(String word1, String word2) {
        int m = word1.length(), n = word2.length();
        int[][] dp = new int[m + 1][n + 1];
        for (int i = 0; i <= m; i++) dp[i][0] = i; // delete all of word1 to match empty word2
        for (int j = 0; j <= n; j++) dp[0][j] = j; // insert all of word2 into empty word1

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1]; // chars match, no operation needed
                } else {
                    dp[i][j] = 1 + Math.min(dp[i - 1][j - 1], Math.min(dp[i - 1][j], dp[i][j - 1]));
                    // dp[i-1][j-1] = replace, dp[i-1][j] = delete, dp[i][j-1] = insert
                }
            }
        }
        return dp[m][n];
    }
}
