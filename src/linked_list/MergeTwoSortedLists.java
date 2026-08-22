package linked_list;

import java.util.*;

/**
 * 2. MERGE TWO SORTED LISTS
 */
public class MergeTwoSortedLists {

    // BASIC: dump both into array, sort, rebuild -> O((m+n) log(m+n)) time, O(m+n) space
    public ListNode mergeTwoListsBasic(ListNode l1, ListNode l2) {
        List<Integer> values = new ArrayList<>();
        for (ListNode c = l1; c != null; c = c.next) values.add(c.val);
        for (ListNode c = l2; c != null; c = c.next) values.add(c.val);
        Collections.sort(values);
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        for (int v : values) {
            tail.next = new ListNode(v);
            tail = tail.next;
        }
        return dummy.next;
    }

    // ADVANCED: recursive merge -> O(m+n) time, O(m+n) space (call stack)
    public ListNode mergeTwoListsAdvanced(ListNode l1, ListNode l2) {
        if (l1 == null) return l2;
        if (l2 == null) return l1;
        if (l1.val <= l2.val) {
            l1.next = mergeTwoListsAdvanced(l1.next, l2);
            return l1;
        } else {
            l2.next = mergeTwoListsAdvanced(l1, l2.next);
            return l2;
        }
    }

    // OPTIMAL: iterative merge with dummy head -> O(m+n) time, O(1) extra space
    public ListNode mergeTwoListsOptimal(ListNode l1, ListNode l2) {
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
        tail.next = (l1 != null) ? l1 : l2; // attach whichever list has leftovers
        return dummy.next;
    }
}
