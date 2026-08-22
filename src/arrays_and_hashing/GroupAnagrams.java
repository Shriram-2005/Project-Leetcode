package arrays_and_hashing;

import java.util.*;

/**
 * 4. GROUP ANAGRAMS
 * Group strings that are anagrams of each other.
 */
public class GroupAnagrams {

    // BASIC: for each string, compare against every group's representative -> O(n^2 * k log k)
    public List<List<String>> groupAnagramsBasic(String[] strs) {
        List<List<String>> groups = new ArrayList<>();
        for (String s : strs) {
            char[] sSorted = s.toCharArray();
            Arrays.sort(sSorted);
            String sKey = new String(sSorted);
            boolean placed = false;
            for (List<String> group : groups) {
                char[] repSorted = group.get(0).toCharArray();
                Arrays.sort(repSorted);
                if (new String(repSorted).equals(sKey)) {
                    group.add(s);
                    placed = true;
                    break;
                }
            }
            if (!placed) {
                List<String> newGroup = new ArrayList<>();
                newGroup.add(s);
                groups.add(newGroup);
            }
        }
        return groups;
    }

    // ADVANCED: HashMap keyed by sorted string -> O(n * k log k) time, O(n * k) space
    public List<List<String>> groupAnagramsAdvanced(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for (String s : strs) {
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars); // sorted string acts as the anagram signature
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(map.values());
    }

    // OPTIMAL: HashMap keyed by character frequency count (avoids sorting) -> O(n * k) time
    public List<List<String>> groupAnagramsOptimal(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for (String s : strs) {
            int[] count = new int[26];
            for (char c : s.toCharArray()) {
                count[c - 'a']++;
            }
            // build a unique key from the frequency array, e.g. "1#0#0#2..."
            StringBuilder keyBuilder = new StringBuilder();
            for (int c : count) {
                keyBuilder.append(c).append('#');
            }
            String key = keyBuilder.toString();
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(map.values());
    }
}
