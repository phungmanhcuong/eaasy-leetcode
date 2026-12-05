class Solution {
    public ListNode removeElements(ListNode head, int val) {
        ListNode dummy = new ListNode(0, head); // the head may be removed: give it a predecessor
        ListNode prev = dummy;
        while (prev.next != null) {
            if (prev.next.val == val) {
                prev.next = prev.next.next; // unlink; stay: the new successor must be checked too
            } else {
                prev = prev.next;
            }
        }
        return dummy.next;
    }
}
