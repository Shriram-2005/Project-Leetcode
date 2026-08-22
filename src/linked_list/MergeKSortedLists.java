package linked_list;

import java.util.*;

/**
 * 5. MERGE K SORTED LISTS
 */
public class MergeKSortedLists {

    // BASIC: dump all values, sort, rebuild -> O(N log N) time where N = total nodes, O(N) space
    public ListNode mergeKListsBasic(ListNode[] lists) {
        List<Integer> values = new ArrayList<>();
        for (ListNode list : lists) {
            for (ListNode c = list; c != null; c = c.next) values.add(c.val);
        }
        Collections.sort(values);
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        for (int v : values) {
            tail.next = new ListNode(v);
            tail = tail.next;
        }
        return dummy.next;
    }

    // ADVANCED: merge lists one at a time sequentially using mergeTwoLists -> O(k*N) time
    public ListNode mergeKListsAdvanced(ListNode[] lists) {
        if (lists.length == 0) return null;
        ListNode result = lists[0];
        for (int i = 1; i < lists.length; i++) {
            result = mergeTwoListsOptimal(result, lists[i]);
        }
        return result;
    }

    // OPTIMAL: min-heap of list heads, always pull the smallest -> O(N log k) time, O(k) space
    public ListNode mergeKListsOptimal(ListNode[] lists) {
        PriorityQueue<ListNode> minHeap = new PriorityQueue<>((a, b) -> a.val - b.val);
        for (ListNode list : lists) {
            if (list != null) minHeap.offer(list);
        }

        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        while (!minHeap.isEmpty()) {
            ListNode smallest = minHeap.poll();
            tail.next = smallest;
            tail = tail.next;
            if (smallest.next != null) {
                minHeap.offer(smallest.next); // push the next node from the same list
            }
        }
        return dummy.next;
    }
    
    // Helper method needed for the ADVANCED solution to remain self-contained
    private ListNode mergeTwoListsOptimal(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        while (l1 != null && l2 != null) {
            if (l1.val <= l2.val) {
                tail.next = l1;
                l1 = l1.next;
            } else {
                tail.next = l2;
                l2 = l2.next;
            }
            tail = tail.next;
        }
        tail.next = (l1 != null) ? l1 : l2;
        return dummy.next;
    }
}
