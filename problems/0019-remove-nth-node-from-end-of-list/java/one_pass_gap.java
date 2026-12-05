class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0, head); // so that removing the head is not a special case
        ListNode fast = dummy;
        ListNode slow = dummy;
        for (int i = 0; i < n; i++) {
            fast = fast.next; // fast is now n nodes ahead of slow
        }
        while (fast.next != null) { // move both until fast is the last node
            fast = fast.next;
            slow = slow.next;
        }
        slow.next = slow.next.next; // slow is the node before the one to remove
        return dummy.next;
    }
}
