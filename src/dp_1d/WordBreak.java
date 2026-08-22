package dp_1d;

import java.util.*;

/**
 * 5. WORD BREAK - can string be segmented into dictionary words?
 */
public class WordBreak {

    // BASIC: plain recursion trying every possible split point -> O(2^n) time
    public boolean wordBreakBasic(String s, List<String> wordDict) {
        Set<String> dict = new HashSet<>(wordDict);
        return wordBreakBasicHelper(s, 0, dict);
    }
    
    private boolean wordBreakBasicHelper(String s, int start, Set<String> dict) {
        if (start == s.length()) return true;
        for (int end = start + 1; end <= s.length(); end++) {
            if (dict.contains(s.substring(start, end)) && wordBreakBasicHelper(s, end, dict)) {
                return true;
            }
        }
        return false;
    }

    // ADVANCED: top-down memoization -> O(n^2) time, O(n) space
    public boolean wordBreakAdvanced(String s, List<String> wordDict) {
        Set<String> dict = new HashSet<>(wordDict);
        Boolean[] memo = new Boolean[s.length()];
        return wordBreakAdvancedHelper(s, 0, dict, memo);
    }
    
    private boolean wordBreakAdvancedHelper(String s, int start, Set<String> dict, Boolean[] memo) {
        if (start == s.length()) return true;
        if (memo[start] != null) return memo[start];
        for (int end = start + 1; end <= s.length(); end++) {
            if (dict.contains(s.substring(start, end)) && wordBreakAdvancedHelper(s, end, dict, memo)) {
                return memo[start] = true;
            }
        }
        return memo[start] = false;
    }

    // OPTIMAL: bottom-up DP, dp[i] = true if s[0..i) can be segmented -> O(n^2) time, O(n) space, no recursion overhead
    public boolean wordBreakOptimal(String s, List<String> wordDict) {
        Set<String> dict = new HashSet<>(wordDict);
        int n = s.length();
        boolean[] dp = new boolean[n + 1];
        dp[0] = true; // empty string is trivially segmentable

        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                if (dp[j] && dict.contains(s.substring(j, i))) {
                    dp[i] = true;
                    break; // no need to check other split points once one works
                }
            }
        }
        return dp[n];
    }
}
