class Solution {
    public ListNode insertionSortList(ListNode head) {
        ListNode dummy = new ListNode(0, head); // in front of the sorted part
        ListNode tail = head; // last node of the sorted part
        while (tail != null && tail.next != null) {
            ListNode cur = tail.next; // the next node to insert
            if (cur.val >= tail.val) {
                tail = cur; // already in place: the sorted part just grows
                continue;
            }
            tail.next = cur.next; // unlink cur
            ListNode prev = dummy;
            while (prev.next.val <= cur.val) { // find the last node not larger than cur (stable)
                prev = prev.next;
            }
            cur.next = prev.next; // insert cur after prev
            prev.next = cur;
        }
        return dummy.next;
    }
}
