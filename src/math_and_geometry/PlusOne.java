package math_and_geometry;

/**
 * 5. PLUS ONE - add one to a number represented as an array of digits
 */
public class PlusOne {

    // BASIC: convert array to a number (or BigInteger for large arrays), add 1, convert back -> works but has overflow risk for int/long
    public int[] plusOneBasic(int[] digits) {
        java.math.BigInteger num = java.math.BigInteger.ZERO;
        for (int d : digits) {
            num = num.multiply(java.math.BigInteger.TEN).add(java.math.BigInteger.valueOf(d));
        }
        num = num.add(java.math.BigInteger.ONE);
        String result = num.toString();
        int[] output = new int[result.length()];
        for (int i = 0; i < result.length(); i++) output[i] = result.charAt(i) - '0';
        return output;
    }

    // ADVANCED: process digits from the end, handle carry with a loop, build a new array if overflow occurs -> O(n) time
    public int[] plusOneAdvanced(int[] digits) {
        int n = digits.length;
        int[] result = digits.clone();
        for (int i = n - 1; i >= 0; i--) {
            if (result[i] < 9) {
                result[i]++;
                return result; // no carry needed, done
            }
            result[i] = 0; // was 9, becomes 0, carry continues
        }
        // if we reach here, all digits were 9 (e.g. 999 -> 1000)
        int[] withCarry = new int[n + 1];
        withCarry[0] = 1;
        return withCarry;
    }

    // OPTIMAL: same carry propagation logic, minimal branching, early return on first non-9 digit -> O(n) time, O(1) extra space (excluding edge case)
    public int[] plusOneOptimal(int[] digits) {
        for (int i = digits.length - 1; i >= 0; i--) {
            if (digits[i] < 9) {
                digits[i]++;
                return digits; // most common case: no carry propagation past this point
            }
            digits[i] = 0;
        }
        // every digit was 9 (only reached in the all-nines edge case)
        int[] result = new int[digits.length + 1];
        result[0] = 1;
        return result;
    }
}
