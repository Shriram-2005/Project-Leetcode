package bit_manipulation;

/**
 * 5. SUM OF TWO INTEGERS - add two integers without using + or -
 */
public class SumOfTwoIntegers {

    // BASIC: simulate addition using a loop that processes one bit at a time with manual carry tracking
    public int getSumBasic(int a, int b) {
        int carry = 0, result = 0;
        for (int i = 0; i < 32; i++) {
            int bitA = (a >> i) & 1;
            int bitB = (b >> i) & 1;
            int sum = bitA ^ bitB ^ carry;
            carry = (bitA & bitB) | (bitA & carry) | (bitB & carry);
            result |= (sum << i);
        }
        return result;
    }

    // ADVANCED: iterative XOR/AND carry propagation loop (no manual per-bit loop, but still iterative) -> O(32) time worst case
    public int getSumAdvanced(int a, int b) {
        while (b != 0) {
            int carry = a & b;      // bits where both a and b are 1 produce a carry
            a = a ^ b;               // sum without carry
            b = carry << 1;          // carry gets shifted to the correct position for the next round
        }
        return a;
    }

    // OPTIMAL: same XOR/carry technique; this IS the standard optimal bitwise addition (no better known approach) -> O(32) time, O(1) space
    public int getSumOptimal(int a, int b) {
        while (b != 0) {
            int carry = (a & b) << 1; // shift the carry immediately for clarity
            a = a ^ b;
            b = carry;
        }
        return a;
    }
}
