package linked_list;

import java.util.*;

/**
 * 4. REORDER LIST (L0->L1->...->Ln reordered to L0->Ln->L1->Ln-1->...)
 */
public class ReorderList {

    // BASIC: dump into array, rebuild using two pointers on the array -> O(n) time, O(n) space
    public void reorderListBasic(ListNode head) {
        if (head == null) return;
        List<ListNode> nodes = new ArrayList<>();
        for (ListNode c = head; c != null; c = c.next) nodes.add(c);

        int left = 0, right = nodes.size() - 1;
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        while (left <= right) {
            tail.next = nodes.get(left++);
            tail = tail.next;
            if (left <= right) {
                tail.next = nodes.get(right--);
                tail = tail.next;
            }
        }
        tail.next = null;
        head.val = dummy.next.val; // not a full clean rebuild, illustrative of naive approach
    }

    // ADVANCED: find middle with slow/fast, reverse second half, but merge non-in-place (uses list of second half nodes)
    public void reorderListAdvanced(ListNode head) {
        if (head == null || head.next == null) return;
        // find middle
        ListNode slow = head, fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        // split into two halves
        ListNode secondHalf = slow.next;
        slow.next = null;

        // reverse second half using extra list storage
        List<ListNode> secondNodes = new ArrayList<>();
        for (ListNode c = secondHalf; c != null; c = c.next) secondNodes.add(c);
        Collections.reverse(secondNodes);

        ListNode first = head;
        for (ListNode node : secondNodes) {
            ListNode firstNext = first.next;
            first.next = node;
            node.next = firstNext;
            first = firstNext;
        }
    }

    // OPTIMAL: find middle (slow/fast) + reverse second half in-place + merge in-place -> O(n) time, O(1) space
    public void reorderListOptimal(ListNode head) {
        if (head == null || head.next == null) return;

        // step 1: find the middle of the list
        ListNode slow = head, fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // step 2: reverse the second half in place
        ListNode secondHalf = slow.next;
        slow.next = null; // terminate first half
        ListNode prev = null;
        while (secondHalf != null) {
            ListNode next = secondHalf.next;
            secondHalf.next = prev;
            prev = secondHalf;
            secondHalf = next;
        }
        ListNode second = prev; // head of reversed second half

        // step 3: merge the two halves alternately
        ListNode first = head;
        while (second != null) {
            ListNode firstNext = first.next;
            ListNode secondNext = second.next;
            first.next = second;
            second.next = firstNext;
            first = firstNext;
            second = secondNext;
        }
    }
}
