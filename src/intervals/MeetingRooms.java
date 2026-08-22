package intervals;

import java.util.*;

/**
 * 4. MEETING ROOMS - can a person attend all meetings? (no overlap allowed)
 */
public class MeetingRooms {

    // BASIC: check every pair for overlap -> O(n^2) time
    public boolean canAttendMeetingsBasic(int[][] intervals) {
        for (int i = 0; i < intervals.length; i++) {
            for (int j = i + 1; j < intervals.length; j++) {
                if (intervals[i][0] < intervals[j][1] && intervals[j][0] < intervals[i][1]) {
                    return false; // overlap found
                }
            }
        }
        return true;
    }

    // ADVANCED: sort by start time, check adjacent pairs only -> O(n log n) time
    public boolean canAttendMeetingsAdvanced(int[][] intervals) {
        int[][] sorted = intervals.clone();
        Arrays.sort(sorted, (a, b) -> a[0] - b[0]);
        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i][0] < sorted[i - 1][1]) return false; // overlaps with previous meeting
        }
        return true;
    }

    // OPTIMAL: same sort + adjacent check, in-place sort avoids extra clone -> O(n log n) time, O(1) extra space
    public boolean canAttendMeetingsOptimal(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] < intervals[i - 1][1]) return false;
        }
        return true;
    }
}
