class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode cur = head;
        while (cur != null && cur.next != null) {
            if (cur.next.val == cur.val) {
                cur.next = cur.next.next; // bypass the copy; stay: the new successor may be a copy too
            } else {
                cur = cur.next;
            }
        }
        return head;
    }
}
