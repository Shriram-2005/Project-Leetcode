package stacks;

import java.util.*;

/**
 * 3. DAILY TEMPERATURES - for each day, how many days until a warmer temperature
 */
public class DailyTemperatures {

    // BASIC: for each day, scan forward until warmer day found -> O(n^2) time
    public int[] dailyTemperaturesBasic(int[] temps) {
        int n = temps.length;
        int[] result = new int[n];
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (temps[j] > temps[i]) {
                    result[i] = j - i;
                    break;
                }
            }
        }
        return result;
    }

    // ADVANCED: track next warmer day per possible temperature value (100 possible values 30-100) -> O(n) time
    public int[] dailyTemperaturesAdvanced(int[] temps) {
        int n = temps.length;
        int[] result = new int[n];
        int[] nextWarmer = new int[101]; // index = temperature, value = next day index with that temp or higher tracked lazily
        Arrays.fill(nextWarmer, Integer.MAX_VALUE);

        for (int i = n - 1; i >= 0; i--) {
            int warmerIndex = Integer.MAX_VALUE;
            for (int t = temps[i] + 1; t <= 100; t++) {
                warmerIndex = Math.min(warmerIndex, nextWarmer[t]);
            }
            if (warmerIndex != Integer.MAX_VALUE) result[i] = warmerIndex - i;
            nextWarmer[temps[i]] = i;
        }
        return result;
    }

    // OPTIMAL: monotonic decreasing stack of indices -> O(n) time, O(n) space
    public int[] dailyTemperaturesOptimal(int[] temps) {
        int n = temps.length;
        int[] result = new int[n];
        Deque<Integer> stack = new ArrayDeque<>(); // holds indices, temps[stack] is decreasing

        for (int i = 0; i < n; i++) {
            // pop all days whose temperature is colder than today -> today is their "next warmer" day
            while (!stack.isEmpty() && temps[i] > temps[stack.peek()]) {
                int prevIndex = stack.pop();
                result[prevIndex] = i - prevIndex;
            }
            stack.push(i);
        }
        return result;
    }
}
