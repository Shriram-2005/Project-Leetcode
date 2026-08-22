package intervals;

import java.util.*;

/**
 * 5. MEETING ROOMS II - minimum number of conference rooms required
 */
public class MeetingRoomsII {

    // BASIC: simulate minute by minute (or event by event) tracking concurrent meetings -> O(n * maxTime) time, very slow
    public int minMeetingRoomsBasic(int[][] intervals) {
        if (intervals.length == 0) return 0;
        int maxTime = 0;
        for (int[] interval : intervals) maxTime = Math.max(maxTime, interval[1]);
        int[] concurrent = new int[maxTime + 1];
        for (int[] interval : intervals) {
            for (int t = interval[0]; t < interval[1]; t++) {
                concurrent[t]++;
            }
        }
        int maxRooms = 0;
        for (int c : concurrent) maxRooms = Math.max(maxRooms, c);
        return maxRooms;
    }

    // ADVANCED: separate sorted start/end arrays, two-pointer sweep -> O(n log n) time, O(n) space
    public int minMeetingRoomsAdvanced(int[][] intervals) {
        int n = intervals.length;
        int[] starts = new int[n];
        int[] ends = new int[n];
        for (int i = 0; i < n; i++) {
            starts[i] = intervals[i][0];
            ends[i] = intervals[i][1];
        }
        Arrays.sort(starts);
        Arrays.sort(ends);

        int rooms = 0, maxRooms = 0;
        int startPtr = 0, endPtr = 0;
        while (startPtr < n) {
            if (starts[startPtr] < ends[endPtr]) {
                rooms++; // a new meeting starts before the earliest ongoing one ends
                startPtr++;
            } else {
                rooms--; // a meeting ended, free up a room
                endPtr++;
            }
            maxRooms = Math.max(maxRooms, rooms);
        }
        return maxRooms;
    }

    // OPTIMAL: min-heap tracking end times of ongoing meetings -> O(n log n) time, O(n) space, intuitive room-allocation model
    public int minMeetingRoomsOptimal(int[][] intervals) {
        if (intervals.length == 0) return 0;
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]); // process meetings in start-time order

        PriorityQueue<Integer> minHeap = new PriorityQueue<>(); // holds end times of rooms currently in use
        minHeap.offer(intervals[0][1]);

        for (int i = 1; i < intervals.length; i++) {
            // if the earliest-ending room is free by the time this meeting starts, reuse it
            if (minHeap.peek() <= intervals[i][0]) {
                minHeap.poll();
            }
            minHeap.offer(intervals[i][1]); // assign this meeting to a room (new or reused)
        }
        return minHeap.size(); // number of rooms still "in use" = min rooms needed overall
    }
}
