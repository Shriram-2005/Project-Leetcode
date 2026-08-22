package dp_2d;

/**
 * 2. LONGEST COMMON SUBSEQUENCE
 */
public class LongestCommonSubsequence {

    // BASIC: plain recursion -> O(2^(m+n)) time
    public int longestCommonSubsequenceBasic(String text1, String text2) {
        return lcsBasicHelper(text1, text2, 0, 0);
    }
    
    private int lcsBasicHelper(String a, String b, int i, int j) {
        if (i == a.length() || j == b.length()) return 0;
        if (a.charAt(i) == b.charAt(j)) return 1 + lcsBasicHelper(a, b, i + 1, j + 1);
        return Math.max(lcsBasicHelper(a, b, i + 1, j), lcsBasicHelper(a, b, i, j + 1));
    }

    // ADVANCED: top-down memoization -> O(m*n) time, O(m*n) space
    public int longestCommonSubsequenceAdvanced(String text1, String text2) {
        Integer[][] memo = new Integer[text1.length()][text2.length()];
        return lcsAdvancedHelper(text1, text2, 0, 0, memo);
    }
    
    private int lcsAdvancedHelper(String a, String b, int i, int j, Integer[][] memo) {
        if (i == a.length() || j == b.length()) return 0;
        if (memo[i][j] != null) return memo[i][j];
        if (a.charAt(i) == b.charAt(j)) return memo[i][j] = 1 + lcsAdvancedHelper(a, b, i + 1, j + 1, memo);
        return memo[i][j] = Math.max(lcsAdvancedHelper(a, b, i + 1, j, memo), lcsAdvancedHelper(a, b, i, j + 1, memo));
    }

    // OPTIMAL: bottom-up DP table -> O(m*n) time, O(m*n) space, no recursion overhead
    public int longestCommonSubsequenceOptimal(String text1, String text2) {
        int m = text1.length(), n = text2.length();
        int[][] dp = new int[m + 1][n + 1];
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[m][n];
    }
}
