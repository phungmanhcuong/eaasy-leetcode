class Solution {
    public ListNode reverseList(ListNode head) {
        if (head == null || head.next == null) {
            return head; // nothing or one node: already reversed
        }
        ListNode newHead = reverseList(head.next); // the rest, reversed; head.next is now its LAST node
        head.next.next = head; // hang the old head behind it
        head.next = null;
        return newHead;
    }
}
