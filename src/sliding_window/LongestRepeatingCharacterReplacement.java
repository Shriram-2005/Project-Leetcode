package sliding_window;

/**
 * 4. LONGEST REPEATING CHARACTER REPLACEMENT
 */
public class LongestRepeatingCharacterReplacement {

    // BASIC: check every substring, count max frequency char, verify replacements needed <= k -> O(n^2 * 26)
    public int characterReplacementBasic(String s, int k) {
        int maxLen = 0;
        for (int i = 0; i < s.length(); i++) {
            int[] freq = new int[26];
            int maxCount = 0;
            for (int j = i; j < s.length(); j++) {
                freq[s.charAt(j) - 'A']++;
                maxCount = Math.max(maxCount, freq[s.charAt(j) - 'A']);
                int windowLen = j - i + 1;
                if (windowLen - maxCount <= k) {
                    maxLen = Math.max(maxLen, windowLen);
                }
            }
        }
        return maxLen;
    }

    // ADVANCED: sliding window, shrink window whenever invalid (maxCount tracked but re-scanned occasionally)
    public int characterReplacementAdvanced(String s, int k) {
        int[] freq = new int[26];
        int left = 0, maxCount = 0, maxLen = 0;
        for (int right = 0; right < s.length(); right++) {
            freq[s.charAt(right) - 'A']++;
            maxCount = Math.max(maxCount, freq[s.charAt(right) - 'A']);

            while ((right - left + 1) - maxCount > k) {
                freq[s.charAt(left) - 'A']--;
                left++;
                // recompute maxCount fully after shrinking (slightly less optimal, adds a scan)
                maxCount = 0;
                for (int f : freq) maxCount = Math.max(maxCount, f);
            }
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }

    // OPTIMAL: sliding window where maxCount is never decreased (window only grows or shifts, never shrinks net length) -> O(n) time
    public int characterReplacementOptimal(String s, int k) {
        int[] freq = new int[26];
        int left = 0, maxCount = 0, maxLen = 0;
        for (int right = 0; right < s.length(); right++) {
            freq[s.charAt(right) - 'A']++;
            maxCount = Math.max(maxCount, freq[s.charAt(right) - 'A']);

            // if window is invalid, shrink by exactly one from the left (window length stays same or grows overall)
            if ((right - left + 1) - maxCount > k) {
                freq[s.charAt(left) - 'A']--;
                left++;
            }
            // note: maxLen is always window size at this point since window never shrinks in net size
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }
}
