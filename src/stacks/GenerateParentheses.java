package stacks;

import java.util.*;

/**
 * 4. GENERATE PARENTHESES - generate all valid combinations of n pairs
 */
public class GenerateParentheses {

    // BASIC: generate ALL 2^(2n) strings, filter valid ones -> extremely wasteful exponential
    public List<String> generateParenthesisBasic(int n) {
        List<String> all = new ArrayList<>();
        generateAllCombos(new StringBuilder(), 2 * n, all);
        List<String> valid = new ArrayList<>();
        for (String s : all) {
            if (isValidOptimal(s)) valid.add(s); // reuse validity checker
        }
        return valid;
    }

    private void generateAllCombos(StringBuilder sb, int maxLen, List<String> result) {
        if (sb.length() == maxLen) {
            result.add(sb.toString());
            return;
        }
        sb.append('(');
        generateAllCombos(sb, maxLen, result);
        sb.deleteCharAt(sb.length() - 1);
        sb.append(')');
        generateAllCombos(sb, maxLen, result);
        sb.deleteCharAt(sb.length() - 1);
    }

    // We need to bring in isValidOptimal for the basic approach
    private boolean isValidOptimal(String s) {
        Map<Character, Character> pairs = Map.of(')', '(', ']', '[', '}', '{');
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (pairs.containsKey(c)) {
                if (stack.isEmpty() || stack.pop() != pairs.get(c)) return false;
            } else {
                stack.push(c);
            }
        }
        return stack.isEmpty();
    }

    // ADVANCED: backtracking with open/close counters, pruning invalid paths early
    public List<String> generateParenthesisAdvanced(int n) {
        List<String> result = new ArrayList<>();
        backtrack(result, new StringBuilder(), 0, 0, n);
        return result;
    }

    private void backtrack(List<String> result, StringBuilder current, int open, int close, int max) {
        if (current.length() == max * 2) {
            result.add(current.toString());
            return;
        }
        if (open < max) {
            current.append('(');
            backtrack(result, current, open + 1, close, max);
            current.deleteCharAt(current.length() - 1);
        }
        if (close < open) { // can only close if there's an unmatched open
            current.append(')');
            backtrack(result, current, open, close + 1, max);
            current.deleteCharAt(current.length() - 1);
        }
    }

    // OPTIMAL: same backtracking idea, but this IS already optimal for this problem (no better asymptotic exists,
    // output size is Catalan number). We present it via iterative BFS-style building as an alternative optimal form.
    public List<String> generateParenthesisOptimal(int n) {
        // BFS-based construction: same complexity class as advanced (bounded by Catalan number),
        // shown here as an alternative optimal implementation style using a queue instead of recursion.
        List<String> result = new ArrayList<>();
        Deque<String> queue = new ArrayDeque<>();
        Map<String, int[]> counts = new HashMap<>(); // string -> [openCount, closeCount]
        queue.add("");
        counts.put("", new int[]{0, 0});

        while (!queue.isEmpty()) {
            String curr = queue.poll();
            int[] c = counts.get(curr);
            if (curr.length() == 2 * n) {
                result.add(curr);
                continue;
            }
            if (c[0] < n) {
                String next = curr + "(";
                queue.add(next);
                counts.put(next, new int[]{c[0] + 1, c[1]});
            }
            if (c[1] < c[0]) {
                String next = curr + ")";
                queue.add(next);
                counts.put(next, new int[]{c[0], c[1] + 1});
            }
        }
        return result;
    }
}
