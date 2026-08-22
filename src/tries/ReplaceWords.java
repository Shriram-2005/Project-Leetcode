package tries;

import java.util.*;

/**
 * 5. REPLACE WORDS - replace words in a sentence with their shortest root from a dictionary
 */
public class ReplaceWords {

    // BASIC: for each word in sentence, check every root to see if it's a prefix, pick shortest match -> O(words * roots * L)
    public String replaceWordsBasic(List<String> dictionary, String sentence) {
        String[] words = sentence.split(" ");
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            String bestRoot = word;
            for (String root : dictionary) {
                if (word.startsWith(root) && root.length() < bestRoot.length()) {
                    bestRoot = root;
                }
            }
            result.append(bestRoot).append(" ");
        }
        return result.toString().trim();
    }

    // ADVANCED: sort dictionary by length, use HashSet for O(1) prefix existence checks per length -> O(words * L^2)
    public String replaceWordsAdvanced(List<String> dictionary, String sentence) {
        Set<String> rootSet = new HashSet<>(dictionary);
        String[] words = sentence.split(" ");
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            String found = word;
            for (int i = 1; i <= word.length(); i++) {
                String prefix = word.substring(0, i);
                if (rootSet.contains(prefix)) {
                    found = prefix;
                    break; // shortest prefix found first since we scan left to right
                }
            }
            result.append(found).append(" ");
        }
        return result.toString().trim();
    }

    // OPTIMAL: trie of roots, walk each sentence word down the trie until a root end is found -> O(words * L) time
    public String replaceWordsOptimal(List<String> dictionary, String sentence) {
        ImplementTrie.TrieOptimal.Node root = new ImplementTrie.TrieOptimal.Node();
        for (String word : dictionary) {
            ImplementTrie.TrieOptimal.Node curr = root;
            for (char c : word.toCharArray()) {
                int idx = c - 'a';
                if (curr.children[idx] == null) curr.children[idx] = new ImplementTrie.TrieOptimal.Node();
                curr = curr.children[idx];
            }
            curr.isEnd = true;
        }

        String[] words = sentence.split(" ");
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            ImplementTrie.TrieOptimal.Node curr = root;
            StringBuilder prefix = new StringBuilder();
            boolean replaced = false;
            for (char c : word.toCharArray()) {
                int idx = c - 'a';
                if (curr.children[idx] == null) break; // no matching root, use full word
                prefix.append(c);
                curr = curr.children[idx];
                if (curr.isEnd) { replaced = true; break; } // found shortest root
            }
            result.append(replaced ? prefix.toString() : word).append(" ");
        }
        return result.toString().trim();
    }
}
