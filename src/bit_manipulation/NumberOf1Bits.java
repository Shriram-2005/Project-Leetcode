package bit_manipulation;

/**
 * 1. NUMBER OF 1 BITS (Hamming Weight)
 */
public class NumberOf1Bits {

    // BASIC: convert to binary string, count '1' characters -> O(32) time but with string overhead
    public int hammingWeightBasic(int n) {
        String binary = Integer.toBinaryString(n);
        int count = 0;
        for (char c : binary.toCharArray()) {
            if (c == '1') count++;
        }
        return count;
    }

    // ADVANCED: check each of the 32 bits individually via shifting -> O(32) time, no string allocation
    public int hammingWeightAdvanced(int n) {
        int count = 0;
        for (int i = 0; i < 32; i++) {
            if ((n & (1 << i)) != 0) count++;
        }
        return count;
    }

    // OPTIMAL: Brian Kernighan's algorithm, n & (n-1) clears the lowest set bit -> O(number of set bits) time, faster average case
    public int hammingWeightOptimal(int n) {
        int count = 0;
        while (n != 0) {
            n &= (n - 1); // clears the lowest set bit each iteration
            count++;
        }
        return count;
    }
}
