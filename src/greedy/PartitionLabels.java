package greedy;

import java.util.*;

/**
 * 2c. PARTITION LABELS - partition string into max parts so each letter appears in only one part
 */
public class PartitionLabels {

    // BASIC: for each character, find its true partition boundary by re-scanning repeatedly -> O(n^2) time
    public List<Integer> partitionLabelsBasic(String s) {
        List<Integer> result = new ArrayList<>();
        int start = 0;
        while (start < s.length()) {
            int end = lastIndexInPartition(s, start);
            result.add(end - start + 1);
            start = end + 1;
        }
        return result;
    }
    
    private int lastIndexInPartition(String s, int start) {
        int end = start;
        int i = start;
        while (i <= end) {
            int last = s.lastIndexOf(s.charAt(i));
            end = Math.max(end, last);
            i++;
        }
        return end;
    }

    // ADVANCED: precompute last occurrence index of every character via HashMap, then scan once -> O(n) time, O(1) space (26 keys)
    public List<Integer> partitionLabelsAdvanced(String s) {
        Map<Character, Integer> lastIndex = new HashMap<>();
        for (int i = 0; i < s.length(); i++) lastIndex.put(s.charAt(i), i);

        List<Integer> result = new ArrayList<>();
        int start = 0, end = 0;
        for (int i = 0; i < s.length(); i++) {
            end = Math.max(end, lastIndex.get(s.charAt(i)));
            if (i == end) {
                result.add(end - start + 1);
                start = i + 1;
            }
        }
        return result;
    }

    // OPTIMAL: same idea but with a fixed-size int[26] array instead of HashMap -> O(n) time, O(1) space, faster constant factor
    public List<Integer> partitionLabelsOptimal(String s) {
        int[] lastIndex = new int[26];
        for (int i = 0; i < s.length(); i++) {
            lastIndex[s.charAt(i) - 'a'] = i; // record the last position each letter appears
        }

        List<Integer> result = new ArrayList<>();
        int start = 0, end = 0;
        for (int i = 0; i < s.length(); i++) {
            end = Math.max(end, lastIndex[s.charAt(i) - 'a']);
            if (i == end) {
                result.add(end - start + 1); // partition closes here, no later char reaches beyond `end`
                start = i + 1;
            }
        }
        return result;
    }
}
