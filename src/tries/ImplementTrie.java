package tries;

import java.util.*;

/**
 * 1. IMPLEMENT TRIE (PREFIX TREE)
 */
public class ImplementTrie {

    // BASIC: back the trie with a HashSet of all words + all prefixes precomputed -> insert O(L^2), lots of wasted space
    public static class TrieBasic {
        private final Set<String> words = new HashSet<>();
        private final Set<String> prefixes = new HashSet<>();
        
        public void insert(String word) {
            words.add(word);
            for (int i = 1; i <= word.length(); i++) prefixes.add(word.substring(0, i));
        }
        
        public boolean search(String word) { return words.contains(word); }
        public boolean startsWith(String prefix) { return prefixes.contains(prefix); }
    }

    // ADVANCED: trie node using a HashMap<Character, Node> for children -> O(L) per op, more overhead than array
    public static class TrieAdvanced {
        public static class Node {
            public Map<Character, Node> children = new HashMap<>();
            public boolean isEnd = false;
        }
        
        private final Node root = new Node();
        
        public void insert(String word) {
            Node curr = root;
            for (char c : word.toCharArray()) {
                curr = curr.children.computeIfAbsent(c, k -> new Node());
            }
            curr.isEnd = true;
        }
        
        public boolean search(String word) {
            Node node = traverse(word);
            return node != null && node.isEnd;
        }
        
        public boolean startsWith(String prefix) {
            return traverse(prefix) != null;
        }
        
        private Node traverse(String s) {
            Node curr = root;
            for (char c : s.toCharArray()) {
                curr = curr.children.get(c);
                if (curr == null) return null;
            }
            return curr;
        }
    }

    // OPTIMAL: trie node using a fixed-size array[26] for children (lowercase only) -> O(L) per op, fastest constant factor
    public static class TrieOptimal {
        public static class Node {
            public Node[] children = new Node[26];
            public boolean isEnd = false;
        }
        
        private final Node root = new Node();
        
        public void insert(String word) {
            Node curr = root;
            for (char c : word.toCharArray()) {
                int idx = c - 'a';
                if (curr.children[idx] == null) curr.children[idx] = new Node();
                curr = curr.children[idx];
            }
            curr.isEnd = true;
        }
        
        public boolean search(String word) {
            Node node = traverse(word);
            return node != null && node.isEnd;
        }
        
        public boolean startsWith(String prefix) {
            return traverse(prefix) != null;
        }
        
        private Node traverse(String s) {
            Node curr = root;
            for (char c : s.toCharArray()) {
                int idx = c - 'a';
                if (curr.children[idx] == null) return null;
                curr = curr.children[idx];
            }
            return curr;
        }
    }
}
