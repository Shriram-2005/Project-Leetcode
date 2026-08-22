package tries;

import java.util.*;

/**
 * 4. LONGEST COMMON PREFIX
 */
public class LongestCommonPrefix {

    // BASIC: compare character by character across all strings using nested loops -> O(n * m) time (n strings, m = length)
    public String longestCommonPrefixBasic(String[] strs) {
        if (strs.length == 0) return "";
        String first = strs[0];
        for (int i = 0; i < first.length(); i++) {
            char c = first.charAt(i);
            for (String s : strs) {
                if (i >= s.length() || s.charAt(i) != c) {
                    return first.substring(0, i);
                }
            }
        }
        return first;
    }

    // ADVANCED: horizontal scanning, reduce common prefix incrementally by comparing pairs -> O(n * m) time
    public String longestCommonPrefixAdvanced(String[] strs) {
        if (strs.length == 0) return "";
        String prefix = strs[0];
        for (int i = 1; i < strs.length; i++) {
            while (!strs[i].startsWith(prefix)) {
                prefix = prefix.substring(0, prefix.length() - 1); // shrink prefix until it matches
                if (prefix.isEmpty()) return "";
            }
        }
        return prefix;
    }

    // OPTIMAL: build a trie of all words, walk down while each node has exactly one child and isn't a word end -> O(n*m) time but early-exits well
    public String longestCommonPrefixOptimal(String[] strs) {
        if (strs.length == 0) return "";
        ImplementTrie.TrieOptimal.Node root = new ImplementTrie.TrieOptimal.Node();
        // reuse simple counting: track how many words pass through each node
        Map<ImplementTrie.TrieOptimal.Node, Integer> passCount = new HashMap<>();
        for (String s : strs) {
            ImplementTrie.TrieOptimal.Node curr = root;
            passCount.merge(curr, 1, Integer::sum);
            for (char c : s.toCharArray()) {
                int idx = c - 'a';
                if (curr.children[idx] == null) curr.children[idx] = new ImplementTrie.TrieOptimal.Node();
                curr = curr.children[idx];
                passCount.merge(curr, 1, Integer::sum);
            }
        }

        StringBuilder prefix = new StringBuilder();
        ImplementTrie.TrieOptimal.Node curr = root;
        while (true) {
            int childIdx = -1, childCount = 0;
            for (int i = 0; i < 26; i++) {
                if (curr.children[i] != null) { childIdx = i; childCount++; }
            }
            // stop if there's more than one branch, or this node isn't shared by ALL strings
            if (childCount != 1 || passCount.getOrDefault(curr, 0) != strs.length) break;
            curr = curr.children[childIdx];
            if (passCount.getOrDefault(curr, 0) != strs.length) break;
            prefix.append((char) ('a' + childIdx));
        }
        return prefix.toString();
    }
}
