package linked_list;

import java.util.*;

/**
 * 3. LINKED LIST CYCLE - detect if a cycle exists
 */
public class LinkedListCycle {

    // BASIC: store visited nodes in a HashSet -> O(n) time, O(n) space
    public boolean hasCycleBasic(ListNode head) {
        Set<ListNode> visited = new HashSet<>();
        for (ListNode curr = head; curr != null; curr = curr.next) {
            if (!visited.add(curr)) return true; // already seen this node
        }
        return false;
    }

    // ADVANCED: mark visited nodes by mutating a "visited" flag (requires modifying node structure) -
    // shown conceptually using an IdentityHashMap as a stand-in for a visited marker -> O(n) time, O(n) space
    public boolean hasCycleAdvanced(ListNode head) {
        Map<ListNode, Boolean> visited = new IdentityHashMap<>();
        ListNode curr = head;
        while (curr != null) {
            if (visited.containsKey(curr)) return true;
            visited.put(curr, true);
            curr = curr.next;
        }
        return false;
    }

    // OPTIMAL: Floyd's cycle detection (slow/fast pointers) -> O(n) time, O(1) space
    public boolean hasCycleOptimal(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true; // pointers met -> cycle exists
        }
        return false; // fast reached the end -> no cycle
    }
}
