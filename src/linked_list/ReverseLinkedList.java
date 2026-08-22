package linked_list;

import java.util.*;

/**
 * 1. REVERSE LINKED LIST
 */
public class ReverseLinkedList {

    // BASIC: dump values into a list, rebuild reversed -> O(n) time, O(n) extra space
    public ListNode reverseListBasic(ListNode head) {
        List<Integer> values = new ArrayList<>();
        for (ListNode curr = head; curr != null; curr = curr.next) values.add(curr.val);
        Collections.reverse(values);
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        for (int v : values) {
            tail.next = new ListNode(v);
            tail = tail.next;
        }
        return dummy.next;
    }

    // ADVANCED: recursive reversal -> O(n) time, O(n) space (call stack)
    public ListNode reverseListAdvanced(ListNode head) {
        if (head == null || head.next == null) return head;
        ListNode newHead = reverseListAdvanced(head.next);
        head.next.next = head; // make the next node point back to current
        head.next = null;      // break the old forward link
        return newHead;
    }

    // OPTIMAL: iterative in-place reversal -> O(n) time, O(1) space
    public ListNode reverseListOptimal(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        while (curr != null) {
            ListNode nextTemp = curr.next; // save next before overwriting
            curr.next = prev;              // reverse the pointer
            prev = curr;
            curr = nextTemp;
        }
        return prev; // prev is now the new head
    }
}
