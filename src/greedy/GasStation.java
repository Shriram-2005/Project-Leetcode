package greedy;

/**
 * 3. GAS STATION - find starting index to complete circuit, or -1 if impossible
 */
public class GasStation {

    // BASIC: try every starting station, simulate the full loop -> O(n^2) time
    public int canCompleteCircuitBasic(int[] gas, int[] cost) {
        int n = gas.length;
        for (int start = 0; start < n; start++) {
            int tank = 0;
            boolean success = true;
            for (int i = 0; i < n; i++) {
                int idx = (start + i) % n;
                tank += gas[idx] - cost[idx];
                if (tank < 0) { success = false; break; }
            }
            if (success) return start;
        }
        return -1;
    }

    // ADVANCED: compute total surplus first (quick feasibility check), then simulate from index 0 only if feasible,
    // otherwise fall back to brute force -> still O(n^2) worst case but often faster in practice
    public int canCompleteCircuitAdvanced(int[] gas, int[] cost) {
        int n = gas.length;
        int totalSurplus = 0;
        for (int i = 0; i < n; i++) totalSurplus += gas[i] - cost[i];
        if (totalSurplus < 0) return -1; // impossible regardless of start point

        for (int start = 0; start < n; start++) {
            int tank = 0;
            boolean success = true;
            for (int i = 0; i < n; i++) {
                int idx = (start + i) % n;
                tank += gas[idx] - cost[idx];
                if (tank < 0) { success = false; break; }
            }
            if (success) return start;
        }
        return -1;
    }

    // OPTIMAL: greedy single pass, track running tank and reset start on deficit -> O(n) time, O(1) space
    public int canCompleteCircuitOptimal(int[] gas, int[] cost) {
        int totalTank = 0, currentTank = 0, start = 0;
        for (int i = 0; i < gas.length; i++) {
            int diff = gas[i] - cost[i];
            totalTank += diff;
            currentTank += diff;
            if (currentTank < 0) {
                // can't reach i+1 from current start; try starting fresh from i+1
                start = i + 1;
                currentTank = 0;
            }
        }
        return totalTank >= 0 ? start : -1; // overall surplus must be non-negative for any solution to exist
    }
}
