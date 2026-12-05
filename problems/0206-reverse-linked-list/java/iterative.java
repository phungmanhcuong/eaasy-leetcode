class Solution {
    public ListNode reverseList(ListNode head) {
        ListNode prev = null; // the part already reversed
        ListNode cur = head; // the part still to do
        while (cur != null) {
            ListNode next = cur.next; // save the rest before the link is overwritten
            cur.next = prev; // turn the link around
            prev = cur;
            cur = next;
        }
        return prev;
    }
}
