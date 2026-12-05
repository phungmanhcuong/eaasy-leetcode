class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode dummy = new ListNode(0, head);
        ListNode prev = dummy; // the last node known to stay
        ListNode cur = head;
        while (cur != null) {
            if (cur.next != null && cur.next.val == cur.val) {
                int value = cur.val;
                while (cur != null && cur.val == value) {
                    cur = cur.next; // skip the whole run
                }
                prev.next = cur; // cut the run out; prev does not move: cur may start another run
            } else {
                prev = cur; // a value that occurs once: it stays
                cur = cur.next;
            }
        }
        return dummy.next;
    }
}
