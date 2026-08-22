package bit_manipulation;

/**
 * 3. REVERSE BITS - reverse bits of a 32-bit unsigned integer
 */
public class ReverseBits {

    // BASIC: convert to binary string, pad, reverse string, parse back -> works but heavy string overhead
    public int reverseBitsBasic(int n) {
        String binary = String.format("%32s", Integer.toBinaryString(n)).replace(' ', '0');
        String reversed = new StringBuilder(binary).reverse().toString();
        return (int) Long.parseLong(reversed, 2);
    }

    // ADVANCED: bit-by-bit extraction and placement using a loop -> O(32) time, no string allocation
    public int reverseBitsAdvanced(int n) {
        int result = 0;
        for (int i = 0; i < 32; i++) {
            int bit = (n >> i) & 1;       // extract bit i from the original
            result |= (bit << (31 - i));  // place it at the mirrored position
        }
        return result;
    }

    // OPTIMAL: divide-and-conquer bit swapping (swap in groups of 16, 8, 4, 2, 1) -> O(1) time (fixed 5 operations), fastest constant factor
    public int reverseBitsOptimal(int n) {
        n = (n >>> 16) | (n << 16);
        n = ((n & 0xff00ff00) >>> 8) | ((n & 0x00ff00ff) << 8);
        n = ((n & 0xf0f0f0f0) >>> 4) | ((n & 0x0f0f0f0f) << 4);
        n = ((n & 0xcccccccc) >>> 2) | ((n & 0x33333333) << 2);
        n = ((n & 0xaaaaaaaa) >>> 1) | ((n & 0x55555555) << 1);
        return n;
    }
}
