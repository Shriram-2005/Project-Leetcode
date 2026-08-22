package heap;

import java.util.*;

/**
 * 3. TASK SCHEDULER - min intervals to complete tasks with cooldown n between same tasks
 */
public class TaskScheduler {

    // BASIC: simulate the schedule slot by slot using a frequency map -> O(total_time * 26) time
    public int leastIntervalBasic(char[] tasks, int n) {
        int[] freq = new int[26];
        for (char t : tasks) freq[t - 'A']++;

        int time = 0;
        while (true) {
            int[] snapshot = freq.clone();
            for (int slot = 0; slot < n + 1; slot++) {
                time++;
                int maxIdx = -1;
                for (int i = 0; i < 26; i++) {
                    if (snapshot[i] > 0 && (maxIdx == -1 || snapshot[i] > snapshot[maxIdx])) maxIdx = i;
                }
                if (maxIdx != -1) {
                    snapshot[maxIdx]--;
                    freq[maxIdx]--;
                }
                boolean allDone = Arrays.stream(freq).allMatch(f -> f == 0);
                if (allDone) return time;
            }
        }
    }

    // ADVANCED: max-heap simulation with a cooldown queue -> O(total_time log 26) time
    public int leastIntervalAdvanced(char[] tasks, int n) {
        int[] freq = new int[26];
        for (char t : tasks) freq[t - 'A']++;
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for (int f : freq) if (f > 0) maxHeap.offer(f);

        int time = 0;
        Queue<int[]> cooldown = new LinkedList<>(); // [remainingCount, availableAtTime]
        while (!maxHeap.isEmpty() || !cooldown.isEmpty()) {
            time++;
            if (!maxHeap.isEmpty()) {
                int count = maxHeap.poll() - 1;
                if (count > 0) cooldown.offer(new int[]{count, time + n});
            }
            if (!cooldown.isEmpty() && cooldown.peek()[1] == time) {
                maxHeap.offer(cooldown.poll()[0]);
            }
        }
        return time;
    }

    // OPTIMAL: math formula based on most frequent task count -> O(1) extra beyond counting, O(26) space
    public int leastIntervalOptimal(char[] tasks, int n) {
        int[] freq = new int[26];
        for (char t : tasks) freq[t - 'A']++;
        Arrays.sort(freq);

        int maxFreq = freq[25]; // most frequent task's count
        int idleSlots = (maxFreq - 1) * n; // gaps needed around the most frequent task

        // fill idle slots with other tasks (from second most frequent downward)
        for (int i = 24; i >= 0 && freq[i] > 0; i--) {
            idleSlots -= Math.min(freq[i], maxFreq - 1);
        }
        idleSlots = Math.max(0, idleSlots);
        return tasks.length + idleSlots; // total tasks + any leftover idle time
    }
}
