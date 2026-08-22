package two_pointers;

/**
 * 1. VALID PALINDROME (ignoring non-alphanumeric, case-insensitive)
 */
public class ValidPalindrome {

    // BASIC: build a cleaned string, then compare it to its reverse -> O(n) time, O(n) space
    public boolean isPalindromeBasic(String s) {
        StringBuilder cleaned = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                cleaned.append(Character.toLowerCase(c));
            }
        }
        String forward = cleaned.toString();
        String backward = cleaned.reverse().toString();
        return forward.equals(backward);
    }

    // ADVANCED: clean into char array, then two-pointer compare -> O(n) time, O(n) space
    public boolean isPalindromeAdvanced(String s) {
        char[] chars = s.toLowerCase().replaceAll("[^a-z0-9]", "").toCharArray();
        int left = 0, right = chars.length - 1;
        while (left < right) {
            if (chars[left] != chars[right]) return false;
            left++;
            right--;
        }
        return true;
    }

    // OPTIMAL: two pointers directly on original string, skipping invalid chars in place -> O(n) time, O(1) space
    public boolean isPalindromeOptimal(String s) {
        int left = 0, right = s.length() - 1;
        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) left++;
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) right--;
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
