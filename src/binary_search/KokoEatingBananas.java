package binary_search;

import java.util.Arrays;

/**
 * 4. KOKO EATING BANANAS - minimum eating speed to finish all piles within h hours
 */
public class KokoEatingBananas {

    // BASIC: try every speed from 1 upward until one works -> O(max(piles) * n) time
    public int minEatingSpeedBasic(int[] piles, int h) {
        int maxPile = 0;
        for (int p : piles) maxPile = Math.max(maxPile, p);
        for (int speed = 1; speed <= maxPile; speed++) {
            if (hoursNeeded(piles, speed) <= h) return speed;
        }
        return maxPile;
    }

    // ADVANCED: binary search on the answer (speed), with a straightforward hours calculation -> O(n log(max(piles)))
    public int minEatingSpeedAdvanced(int[] piles, int h) {
        int lo = 1, hi = 0;
        for (int p : piles) hi = Math.max(hi, p);
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (hoursNeeded(piles, mid) <= h) {
                hi = mid; // mid works, try a smaller (slower) speed
            } else {
                lo = mid + 1; // mid too slow, need faster speed
            }
        }
        return lo;
    }

    private long hoursNeeded(int[] piles, int speed) {
        long hours = 0;
        for (int p : piles) {
            hours += (p + speed - 1) / speed; // ceiling division
        }
        return hours;
    }

    // OPTIMAL: same binary search on answer, but with early exit and cleaner overflow-safe math -> O(n log(max(piles)))
    public int minEatingSpeedOptimal(int[] piles, int h) {
        // We use Math.max to avoid Stream overhead if desired, or keep stream for simplicity
        int lo = 1, hi = Arrays.stream(piles).max().getAsInt();
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            long hoursUsed = 0;
            for (int pile : piles) {
                hoursUsed += (pile + mid - 1) / mid;
                if (hoursUsed > h) break; // early exit once we already exceed budget
            }
            if (hoursUsed <= h) hi = mid;
            else lo = mid + 1;
        }
        return lo;
    }
}
