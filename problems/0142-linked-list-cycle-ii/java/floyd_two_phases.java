class Solution {
    public ListNode detectCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                // phase 2: one pointer from the head, one from the meeting point, both one step at a time
                ListNode a = head;
                while (a != slow) {
                    a = a.next;
                    slow = slow.next;
                }
                return a; // they meet at the entrance of the cycle
            }
        }
        return null;
    }
}
