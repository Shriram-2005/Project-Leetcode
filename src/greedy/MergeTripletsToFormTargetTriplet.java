package greedy;

import java.util.*;

/**
 * 5. MERGE TRIPLETS TO FORM TARGET TRIPLET
 */
public class MergeTripletsToFormTargetTriplet {

    // BASIC: try every subset of triplets, check if max per-position equals target -> O(2^n) time
    public boolean mergeTripletsBasic(int[][] triplets, int[] target) {
        int n = triplets.length;
        for (int mask = 1; mask < (1 << n); mask++) {
            int[] merged = {0, 0, 0};
            boolean valid = true;
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    int[] t = triplets[i];
                    if (t[0] > target[0] || t[1] > target[1] || t[2] > target[2]) { valid = false; break; }
                    merged[0] = Math.max(merged[0], t[0]);
                    merged[1] = Math.max(merged[1], t[1]);
                    merged[2] = Math.max(merged[2], t[2]);
                }
            }
            if (valid && Arrays.equals(merged, target)) return true;
        }
        return false;
    }

    // ADVANCED: filter valid triplets (none exceed target) first, then check if target achievable via merge -> O(n) time
    public boolean mergeTripletsAdvanced(int[][] triplets, int[] target) {
        List<int[]> valid = new ArrayList<>();
        for (int[] t : triplets) {
            if (t[0] <= target[0] && t[1] <= target[1] && t[2] <= target[2]) {
                valid.add(t);
            }
        }
        boolean[] found = new boolean[3];
        for (int[] t : valid) {
            for (int i = 0; i < 3; i++) {
                if (t[i] == target[i]) found[i] = true;
            }
        }
        return found[0] && found[1] && found[2];
    }

    // OPTIMAL: single pass, skip invalid triplets immediately, track which positions hit target exactly -> O(n) time, O(1) space
    public boolean mergeTripletsOptimal(int[][] triplets, int[] target) {
        boolean[] found = new boolean[3];
        for (int[] t : triplets) {
            // skip triplets that would overshoot the target in any position (can never contribute)
            if (t[0] > target[0] || t[1] > target[1] || t[2] > target[2]) continue;
            for (int i = 0; i < 3; i++) {
                if (t[i] == target[i]) found[i] = true;
            }
        }
        return found[0] && found[1] && found[2];
    }
}
