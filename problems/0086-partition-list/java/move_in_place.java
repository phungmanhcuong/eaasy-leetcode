class Solution {
    public ListNode partition(ListNode head, int x) {
        ListNode dummy = new ListNode(0, head);
        ListNode boundary = dummy; // last node of the "small" part
        while (boundary.next != null && boundary.next.val < x) {
            boundary = boundary.next; // the leading small nodes are already in place
        }
        ListNode prev = boundary;
        while (prev.next != null) {
            ListNode cur = prev.next;
            if (cur.val < x) {
                prev.next = cur.next; // unlink cur
                cur.next = boundary.next; // and insert it right after the boundary
                boundary.next = cur;
                boundary = cur;
            } else {
                prev = cur;
            }
        }
        return dummy.next;
    }
}
