class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode dummy = new ListNode(0, head);
        ListNode before = dummy;
        for (int i = 1; i < left; i++) {
            before = before.next;
        }
        ListNode first = before.next; // first node of the stretch
        ListNode prev = null;
        ListNode cur = first;
        for (int i = 0; i <= right - left; i++) { // the standard reversal, for right - left + 1 nodes
            ListNode next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;
        }
        before.next = prev; // prev is the new first node of the stretch
        first.next = cur; // cur is the node after the stretch
        return dummy.next;
    }
}
