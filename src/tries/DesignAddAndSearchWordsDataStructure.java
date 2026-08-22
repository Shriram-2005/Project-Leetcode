package tries;

import java.util.*;

/**
 * 2. DESIGN ADD AND SEARCH WORDS DATA STRUCTURE (search supports '.' wildcard)
 */
public class DesignAddAndSearchWordsDataStructure {

    // BASIC: store all words in a list, linear scan with wildcard matching per search -> O(n * L) per search
    public static class WordDictionaryBasic {
        private final List<String> words = new ArrayList<>();
        
        public void addWord(String word) { words.add(word); }
        
        public boolean search(String word) {
            for (String w : words) {
                if (matches(w, word)) return true;
            }
            return false;
        }
        
        private boolean matches(String w, String pattern) {
            if (w.length() != pattern.length()) return false;
            for (int i = 0; i < w.length(); i++) {
                if (pattern.charAt(i) != '.' && pattern.charAt(i) != w.charAt(i)) return false;
            }
            return true;
        }
    }

    // ADVANCED: trie with HashMap children + recursive search handling '.' by trying all children -> better average case
    public static class WordDictionaryAdvanced {
        public static class Node {
            public Map<Character, Node> children = new HashMap<>();
            public boolean isEnd = false;
        }
        
        private final Node root = new Node();
        
        public void addWord(String word) {
            Node curr = root;
            for (char c : word.toCharArray()) {
                curr = curr.children.computeIfAbsent(c, k -> new Node());
            }
            curr.isEnd = true;
        }
        
        public boolean search(String word) {
            return searchHelper(word, 0, root);
        }
        
        private boolean searchHelper(String word, int idx, Node node) {
            if (idx == word.length()) return node.isEnd;
            char c = word.charAt(idx);
            if (c == '.') {
                for (Node child : node.children.values()) {
                    if (searchHelper(word, idx + 1, child)) return true; // try every possible branch
                }
                return false;
            } else {
                Node next = node.children.get(c);
                return next != null && searchHelper(word, idx + 1, next);
            }
        }
    }

    // OPTIMAL: trie with array[26] children for faster lookups + same wildcard DFS -> same complexity, faster constant
    public static class WordDictionaryOptimal {
        public static class Node {
            public Node[] children = new Node[26];
            public boolean isEnd = false;
        }
        
        private final Node root = new Node();
        
        public void addWord(String word) {
            Node curr = root;
            for (char c : word.toCharArray()) {
                int idx = c - 'a';
                if (curr.children[idx] == null) curr.children[idx] = new Node();
                curr = curr.children[idx];
            }
            curr.isEnd = true;
        }
        
        public boolean search(String word) {
            return dfs(word, 0, root);
        }
        
        private boolean dfs(String word, int idx, Node node) {
            if (node == null) return false;
            if (idx == word.length()) return node.isEnd;
            char c = word.charAt(idx);
            if (c == '.') {
                for (Node child : node.children) {
                    if (child != null && dfs(word, idx + 1, child)) return true;
                }
                return false;
            }
            return dfs(word, idx + 1, node.children[c - 'a']);
        }
    }
}
