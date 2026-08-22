package arrays_and_hashing;

import java.util.*;

/**
 * 2. VALID ANAGRAM
 * Check if two strings are anagrams of each other.
 */
public class ValidAnagram {

    // BASIC: sort both strings and compare -> O(n log n) time
    public boolean isAnagramBasic(String s, String t) {
        if (s.length() != t.length()) return false;
        char[] sArr = s.toCharArray();
        char[] tArr = t.toCharArray();
        Arrays.sort(sArr);
        Arrays.sort(tArr);
        return Arrays.equals(sArr, tArr);
    }

    // ADVANCED: use a HashMap to count characters -> O(n) time, O(k) space (k = alphabet size)
    public boolean isAnagramAdvanced(String s, String t) {
        if (s.length() != t.length()) return false;
        Map<Character, Integer> count = new HashMap<>();
        for (char c : s.toCharArray()) {
            count.merge(c, 1, Integer::sum);
        }
        for (char c : t.toCharArray()) {
            if (!count.containsKey(c)) return false;
            count.put(c, count.get(c) - 1);
            if (count.get(c) == 0) count.remove(c);
        }
        return count.isEmpty();
    }

    // OPTIMAL: fixed-size int array (assuming lowercase a-z) -> O(n) time, O(1) space (26 fixed slots)
    public boolean isAnagramOptimal(String s, String t) {
        if (s.length() != t.length()) return false;
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++; // increment for s
            freq[t.charAt(i) - 'a']--; // decrement for t
        }
        for (int f : freq) {
            if (f != 0) return false; // mismatch means not anagram
        }
        return true;
    }
}
