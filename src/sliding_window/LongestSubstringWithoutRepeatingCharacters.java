package sliding_window;

import java.util.*;

/**
 * 2. LONGEST SUBSTRING WITHOUT REPEATING CHARACTERS
 */
public class LongestSubstringWithoutRepeatingCharacters {

    // BASIC: check every substring for uniqueness -> O(n^3) time
    public int lengthOfLongestSubstringBasic(String s) {
        int maxLen = 0;
        for (int i = 0; i < s.length(); i++) {
            for (int j = i; j < s.length(); j++) {
                if (isUnique(s, i, j)) {
                    maxLen = Math.max(maxLen, j - i + 1);
                }
            }
        }
        return maxLen;
    }
    
    private boolean isUnique(String s, int start, int end) {
        Set<Character> seen = new HashSet<>();
        for (int i = start; i <= end; i++) {
            if (!seen.add(s.charAt(i))) return false;
        }
        return true;
    }

    // ADVANCED: sliding window with HashSet, shrink one at a time on duplicate -> O(2n) time
    public int lengthOfLongestSubstringAdvanced(String s) {
        Set<Character> window = new HashSet<>();
        int left = 0, maxLen = 0;
        for (int right = 0; right < s.length(); right++) {
            while (window.contains(s.charAt(right))) {
                window.remove(s.charAt(left));
                left++;
            }
            window.add(s.charAt(right));
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }

    // OPTIMAL: sliding window with HashMap storing last seen index, jump left pointer directly -> O(n) time
    public int lengthOfLongestSubstringOptimal(String s) {
        Map<Character, Integer> lastSeen = new HashMap<>();
        int left = 0, maxLen = 0;
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            if (lastSeen.containsKey(c) && lastSeen.get(c) >= left) {
                // jump left directly past the previous occurrence (no incremental shrinking needed)
                left = lastSeen.get(c) + 1;
            }
            lastSeen.put(c, right);
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }
}
