package stacks;

import java.util.*;

/**
 * 1. VALID PARENTHESES
 */
public class ValidParentheses {

    // BASIC: repeatedly remove matching pairs via string replace -> O(n^2) time (replace scans repeatedly)
    public boolean isValidBasic(String s) {
        int prevLength;
        do {
            prevLength = s.length();
            s = s.replace("()", "").replace("[]", "").replace("{}", "");
        } while (s.length() != prevLength); // keep removing until nothing changes
        return s.isEmpty();
    }

    // ADVANCED: stack with if-else chain for each bracket type -> O(n) time, O(n) space
    public boolean isValidAdvanced(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else {
                if (stack.isEmpty()) return false;
                char top = stack.pop();
                if (c == ')' && top != '(') return false;
                if (c == ']' && top != '[') return false;
                if (c == '}' && top != '{') return false;
            }
        }
        return stack.isEmpty();
    }

    // OPTIMAL: stack with HashMap lookup for cleaner matching -> O(n) time, O(n) space
    public boolean isValidOptimal(String s) {
        Map<Character, Character> pairs = Map.of(')', '(', ']', '[', '}', '{');
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (pairs.containsKey(c)) {
                // closing bracket: top of stack must match its pair
                if (stack.isEmpty() || stack.pop() != pairs.get(c)) return false;
            } else {
                stack.push(c); // opening bracket
            }
        }
        return stack.isEmpty();
    }
}
