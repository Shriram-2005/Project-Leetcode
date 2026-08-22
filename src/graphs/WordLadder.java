package graphs;

import java.util.*;

/**
 * 5. WORD LADDER - shortest transformation sequence length from beginWord to endWord
 */
public class WordLadder {

    // BASIC: BFS, generating neighbors by comparing against every word in the dictionary -> O(n^2 * L) time
    public int ladderLengthBasic(String beginWord, String endWord, List<String> wordList) {
        Set<String> dict = new HashSet<>(wordList);
        if (!dict.contains(endWord)) return 0;
        Queue<String> queue = new LinkedList<>();
        queue.offer(beginWord);
        Set<String> visited = new HashSet<>();
        visited.add(beginWord);
        int steps = 1;

        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                String word = queue.poll();
                if (word.equals(endWord)) return steps;
                for (String candidate : dict) {
                    if (!visited.contains(candidate) && differsByOne(word, candidate)) {
                        visited.add(candidate);
                        queue.offer(candidate);
                    }
                }
            }
            steps++;
        }
        return 0;
    }
    
    private boolean differsByOne(String a, String b) {
        if (a.length() != b.length()) return false;
        int diff = 0;
        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) != b.charAt(i)) diff++;
            if (diff > 1) return false;
        }
        return diff == 1;
    }

    // ADVANCED: BFS generating neighbors by mutating each character position (a-z) -> O(L * 26) per word, much faster
    public int ladderLengthAdvanced(String beginWord, String endWord, List<String> wordList) {
        Set<String> dict = new HashSet<>(wordList);
        if (!dict.contains(endWord)) return 0;
        Queue<String> queue = new LinkedList<>();
        queue.offer(beginWord);
        dict.remove(beginWord); // reuse dict as the visited set by removing words once seen
        int steps = 1;

        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                String word = queue.poll();
                if (word.equals(endWord)) return steps;
                char[] chars = word.toCharArray();
                for (int pos = 0; pos < chars.length; pos++) {
                    char original = chars[pos];
                    for (char c = 'a'; c <= 'z'; c++) {
                        chars[pos] = c;
                        String candidate = new String(chars);
                        if (dict.contains(candidate)) {
                            dict.remove(candidate);
                            queue.offer(candidate);
                        }
                    }
                    chars[pos] = original;
                }
            }
            steps++;
        }
        return 0;
    }

    // OPTIMAL: bidirectional BFS, searching from both beginWord and endWord simultaneously -> much smaller search space
    public int ladderLengthOptimal(String beginWord, String endWord, List<String> wordList) {
        Set<String> dict = new HashSet<>(wordList);
        if (!dict.contains(endWord)) return 0;

        Set<String> frontStart = new HashSet<>();
        Set<String> frontEnd = new HashSet<>();
        frontStart.add(beginWord);
        frontEnd.add(endWord);
        dict.remove(beginWord);
        dict.remove(endWord);

        int steps = 1;
        while (!frontStart.isEmpty() && !frontEnd.isEmpty()) {
            // always expand the smaller frontier to keep the search space minimal
            if (frontStart.size() > frontEnd.size()) {
                Set<String> temp = frontStart; frontStart = frontEnd; frontEnd = temp;
            }

            Set<String> nextFront = new HashSet<>();
            for (String word : frontStart) {
                char[] chars = word.toCharArray();
                for (int pos = 0; pos < chars.length; pos++) {
                    char original = chars[pos];
                    for (char c = 'a'; c <= 'z'; c++) {
                        chars[pos] = c;
                        String candidate = new String(chars);
                        if (frontEnd.contains(candidate)) {
                            return steps + 1; // frontiers met -> found shortest path
                        }
                        if (dict.contains(candidate)) {
                            dict.remove(candidate);
                            nextFront.add(candidate);
                        }
                    }
                    chars[pos] = original;
                }
            }
            frontStart = nextFront;
            steps++;
        }
        return 0;
    }
}
