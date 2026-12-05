class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode dummy = new ListNode(0, head);
        ListNode before = dummy; // the node in front of the stretch
        for (int i = 1; i < left; i++) {
            before = before.next;
        }
        ListNode tail = before.next; // first node of the stretch; it ends up as its last
        for (int i = 0; i < right - left; i++) {
            ListNode move = tail.next; // take the node after the tail ...
            tail.next = move.next;
            move.next = before.next; // ... and put it at the front of the stretch
            before.next = move;
        }
        return dummy.next;
    }
}
