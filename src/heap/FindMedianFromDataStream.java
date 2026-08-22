package heap;

import java.util.*;

/**
 * 4. FIND MEDIAN FROM DATA STREAM
 */
public class FindMedianFromDataStream {

    // BASIC: store all numbers in a list, sort on every query -> add O(1), findMedian O(n log n)
    public static class MedianFinderBasic {
        private final List<Integer> nums = new ArrayList<>();
        public void addNum(int num) { nums.add(num); }
        public double findMedian() {
            List<Integer> sorted = new ArrayList<>(nums);
            Collections.sort(sorted);
            int n = sorted.size();
            if (n % 2 == 1) return sorted.get(n / 2);
            return (sorted.get(n / 2 - 1) + sorted.get(n / 2)) / 2.0;
        }
    }

    // ADVANCED: maintain a sorted list, insert via binary search -> add O(n) (due to shifting), findMedian O(1)
    public static class MedianFinderAdvanced {
        private final List<Integer> sorted = new ArrayList<>();
        public void addNum(int num) {
            int lo = 0, hi = sorted.size();
            while (lo < hi) {
                int mid = lo + (hi - lo) / 2;
                if (sorted.get(mid) < num) lo = mid + 1;
                else hi = mid;
            }
            sorted.add(lo, num); // insertion shifts elements -> O(n)
        }
        public double findMedian() {
            int n = sorted.size();
            if (n % 2 == 1) return sorted.get(n / 2);
            return (sorted.get(n / 2 - 1) + sorted.get(n / 2)) / 2.0;
        }
    }

    // OPTIMAL: two heaps (max-heap for lower half, min-heap for upper half) -> add O(log n), findMedian O(1)
    public static class MedianFinderOptimal {
        private final PriorityQueue<Integer> lowerHalf = new PriorityQueue<>(Collections.reverseOrder()); // max-heap
        private final PriorityQueue<Integer> upperHalf = new PriorityQueue<>(); // min-heap

        public void addNum(int num) {
            // always add to lowerHalf first, then rebalance
            lowerHalf.offer(num);
            upperHalf.offer(lowerHalf.poll()); // move the max of lowerHalf into upperHalf

            // keep lowerHalf size == upperHalf size or exactly one more
            if (upperHalf.size() > lowerHalf.size()) {
                lowerHalf.offer(upperHalf.poll());
            }
        }

        public double findMedian() {
            if (lowerHalf.size() > upperHalf.size()) {
                return lowerHalf.peek();
            }
            return (lowerHalf.peek() + upperHalf.peek()) / 2.0;
        }
    }
}
