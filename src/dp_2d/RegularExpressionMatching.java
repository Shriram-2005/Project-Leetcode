package dp_2d;

import java.util.*;

/**
 * 5. REGULAR EXPRESSION MATCHING (supports '.' and '*')
 */
public class RegularExpressionMatching {

    // BASIC: plain recursion -> exponential time without memoization
    public boolean isMatchBasic(String s, String p) {
        return matchBasicHelper(s, p, 0, 0);
    }
    
    private boolean matchBasicHelper(String s, String p, int i, int j) {
        if (j == p.length()) return i == s.length();
        boolean firstMatch = i < s.length() && (p.charAt(j) == s.charAt(i) || p.charAt(j) == '.');

        if (j + 1 < p.length() && p.charAt(j + 1) == '*') {
            // try zero occurrences of p[j], or one+ occurrences if firstMatch
            return matchBasicHelper(s, p, i, j + 2) || (firstMatch && matchBasicHelper(s, p, i + 1, j));
        }
        return firstMatch && matchBasicHelper(s, p, i + 1, j + 1);
    }

    // ADVANCED: top-down memoization -> O(m*n) time, O(m*n) space
    public boolean isMatchAdvanced(String s, String p) {
        Map<Long, Boolean> memo = new HashMap<>();
        return matchAdvancedHelper(s, p, 0, 0, memo);
    }
    
    private boolean matchAdvancedHelper(String s, String p, int i, int j, Map<Long, Boolean> memo) {
        long key = (long) i * 1000 + j; // combine indices into a unique key
        if (memo.containsKey(key)) return memo.get(key);

        boolean result;
        if (j == p.length()) {
            result = (i == s.length());
        } else {
            boolean firstMatch = i < s.length() && (p.charAt(j) == s.charAt(i) || p.charAt(j) == '.');
            if (j + 1 < p.length() && p.charAt(j + 1) == '*') {
                result = matchAdvancedHelper(s, p, i, j + 2, memo)
                      || (firstMatch && matchAdvancedHelper(s, p, i + 1, j, memo));
            } else {
                result = firstMatch && matchAdvancedHelper(s, p, i + 1, j + 1, memo);
            }
        }
        memo.put(key, result);
        return result;
    }

    // OPTIMAL: bottom-up DP table -> O(m*n) time, O(m*n) space, no recursion overhead
    public boolean isMatchOptimal(String s, String p) {
        int m = s.length(), n = p.length();
        boolean[][] dp = new boolean[m + 1][n + 1];
        dp[0][0] = true; // empty string matches empty pattern

        // handle patterns like a*, a*b*, a*b*c* matching empty string
        for (int j = 1; j <= n; j++) {
            if (p.charAt(j - 1) == '*') {
                dp[0][j] = dp[0][j - 2]; // '*' can eliminate the preceding character entirely
            }
        }

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                char pc = p.charAt(j - 1);
                if (pc == '*') {
                    dp[i][j] = dp[i][j - 2]; // treat "x*" as zero occurrences
                    char prevPatternChar = p.charAt(j - 2);
                    if (prevPatternChar == '.' || prevPatternChar == s.charAt(i - 1)) {
                        dp[i][j] = dp[i][j] || dp[i - 1][j]; // one or more occurrences of prevPatternChar
                    }
                } else if (pc == '.' || pc == s.charAt(i - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                }
                // else dp[i][j] stays false (no match)
            }
        }
        return dp[m][n];
    }
}
