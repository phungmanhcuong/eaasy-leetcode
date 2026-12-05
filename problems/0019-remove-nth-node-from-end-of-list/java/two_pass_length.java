class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int length = 0;
        for (ListNode node = head; node != null; node = node.next) {
            length++;
        }
        ListNode dummy = new ListNode(0, head);
        ListNode prev = dummy;
        for (int i = 0; i < length - n; i++) { // the node to remove has index length - n from the front
            prev = prev.next;
        }
        prev.next = prev.next.next;
        return dummy.next;
    }
}
