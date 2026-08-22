package greedy;

import java.util.*;

/**
 * 4. HAND OF STRAIGHTS - can hand be split into groups of W consecutive cards?
 */
public class HandOfStraights {

    // BASIC: repeatedly find smallest remaining card, try to build a full group by linear search each time -> O(n^2/W) roughly
    public boolean isNStraightHandBasic(int[] hand, int groupSize) {
        if (hand.length % groupSize != 0) return false;
        List<Integer> cards = new ArrayList<>();
        for (int c : hand) cards.add(c);

        while (!cards.isEmpty()) {
            Collections.sort(cards);
            int start = cards.get(0);
            for (int i = 0; i < groupSize; i++) {
                int target = start + i;
                if (!cards.remove(Integer.valueOf(target))) return false; // Integer.valueOf avoids removing by index
            }
        }
        return true;
    }

    // ADVANCED: TreeMap of counts, greedily consume groups starting from the smallest available card -> O(n log n) time
    public boolean isNStraightHandAdvanced(int[] hand, int groupSize) {
        if (hand.length % groupSize != 0) return false;
        TreeMap<Integer, Integer> count = new TreeMap<>();
        for (int c : hand) count.merge(c, 1, Integer::sum);

        while (!count.isEmpty()) {
            int start = count.firstKey();
            for (int i = 0; i < groupSize; i++) {
                int card = start + i;
                if (!count.containsKey(card)) return false;
                count.merge(card, -1, Integer::sum);
                if (count.get(card) == 0) count.remove(card);
            }
        }
        return true;
    }

    // OPTIMAL: same TreeMap approach; this is already the standard optimal solution -> O(n log n) time, O(n) space
    public boolean isNStraightHandOptimal(int[] hand, int groupSize) {
        if (hand.length % groupSize != 0) return false;
        TreeMap<Integer, Integer> count = new TreeMap<>();
        for (int c : hand) count.merge(c, 1, Integer::sum);

        for (int start : new ArrayList<>(count.keySet())) {
            int need = count.getOrDefault(start, 0);
            if (need <= 0) continue; // already consumed as part of an earlier group
            for (int i = 0; i < groupSize; i++) {
                int card = start + i;
                int available = count.getOrDefault(card, 0);
                if (available < need) return false; // can't form 'need' groups starting here
                count.put(card, available - need);
            }
        }
        return true;
    }
}
