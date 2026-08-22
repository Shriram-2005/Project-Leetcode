package math_and_geometry;

import java.util.*;

/**
 * 4. HAPPY NUMBER - determine if repeatedly summing squares of digits eventually reaches 1
 */
public class HappyNumber {

    // BASIC: use a HashSet to detect cycles -> O(log n) per iteration, O(cycle length) space
    public boolean isHappyBasic(int n) {
        Set<Integer> seen = new HashSet<>();
        while (n != 1 && !seen.contains(n)) {
            seen.add(n);
            n = sumOfSquaredDigits(n);
        }
        return n == 1;
    }
    
    private int sumOfSquaredDigits(int n) {
        int sum = 0;
        while (n > 0) {
            int digit = n % 10;
            sum += digit * digit;
            n /= 10;
        }
        return sum;
    }

    // ADVANCED: same HashSet cycle detection, but factored more cleanly with early exits -> same complexity, cleaner style
    public boolean isHappyAdvanced(int n) {
        Set<Integer> seen = new HashSet<>();
        int current = n;
        while (current != 1) {
            if (!seen.add(current)) return false; // add() returns false if already present -> cycle detected
            current = sumOfSquaredDigits(current);
        }
        return true;
    }

    // OPTIMAL: Floyd's cycle detection (slow/fast pointers), no extra HashSet needed -> O(log n) time, O(1) space
    public boolean isHappyOptimal(int n) {
        int slow = n, fast = sumOfSquaredDigits(n);
        while (fast != 1 && slow != fast) {
            slow = sumOfSquaredDigits(slow);
            fast = sumOfSquaredDigits(sumOfSquaredDigits(fast));
        }
        return fast == 1;
    }
}
