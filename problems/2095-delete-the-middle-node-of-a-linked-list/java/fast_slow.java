class Solution {
    public ListNode deleteMiddle(ListNode head) {
        if (head.next == null) {
            return null; // the only node is the middle
        }
        ListNode slow = head;
        ListNode fast = head.next.next; // a head start, so slow stops just before the middle
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        slow.next = slow.next.next;
        return head;
    }
}
