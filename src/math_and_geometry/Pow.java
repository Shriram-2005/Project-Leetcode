package math_and_geometry;

/**
 * 6. POW(X, N) - implement pow(x, n), i.e. x raised to the power n
 */
public class Pow {

    // BASIC: multiply x by itself n times in a loop -> O(n) time
    public double myPowBasic(double x, int n) {
        long exponent = n; // use long to safely handle Integer.MIN_VALUE negation
        double base = x;
        boolean negative = exponent < 0;
        if (negative) exponent = -exponent;

        double result = 1.0;
        for (long i = 0; i < exponent; i++) {
            result *= base;
        }
        return negative ? 1.0 / result : result;
    }

    // ADVANCED: recursive fast exponentiation (divide exponent by 2 each call) -> O(log n) time, O(log n) space (call stack)
    public double myPowAdvanced(double x, int n) {
        long exponent = n;
        if (exponent < 0) {
            x = 1 / x;
            exponent = -exponent;
        }
        return fastPowRecursive(x, exponent);
    }
    
    private double fastPowRecursive(double x, long n) {
        if (n == 0) return 1.0;
        double half = fastPowRecursive(x, n / 2);
        if (n % 2 == 0) {
            return half * half;
        } else {
            return half * half * x; // odd exponent: one extra factor of x
        }
    }

    // OPTIMAL: iterative fast exponentiation (binary exponentiation) -> O(log n) time, O(1) space, no recursion overhead
    public double myPowOptimal(double x, int n) {
        long exponent = n; // guards against overflow when n == Integer.MIN_VALUE
        if (exponent < 0) {
            x = 1 / x;
            exponent = -exponent;
        }

        double result = 1.0;
        double currentProduct = x;
        while (exponent > 0) {
            if ((exponent & 1) == 1) {
                // this bit of the exponent is set, include currentProduct in the result
                result *= currentProduct;
            }
            currentProduct *= currentProduct; // square the base for the next bit position
            exponent >>= 1;
        }
        return result;
    }
}
