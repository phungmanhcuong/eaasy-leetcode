class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(0, head);
        ListNode groupPrev = dummy; // the node in front of the group
        while (true) {
            ListNode kth = groupPrev;
            for (int i = 0; i < k && kth != null; i++) {
                kth = kth.next;
            }
            if (kth == null) {
                break; // fewer than k nodes left: they stay as they are
            }
            ListNode groupNext = kth.next;
            // reverse the group; starting with prev = groupNext links the new tail to the rest at once
            ListNode prev = groupNext;
            ListNode cur = groupPrev.next;
            while (cur != groupNext) {
                ListNode next = cur.next;
                cur.next = prev;
                prev = cur;
                cur = next;
            }
            ListNode newTail = groupPrev.next; // the old first node is now the last of the group
            groupPrev.next = kth; // the old k-th node is now the first
            groupPrev = newTail;
        }
        return dummy.next;
    }
}
