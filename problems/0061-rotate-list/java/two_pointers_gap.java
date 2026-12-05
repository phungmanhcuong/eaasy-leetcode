class Solution {
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null) {
            return null;
        }
        int n = 0;
        for (ListNode node = head; node != null; node = node.next) {
            n++;
        }
        k %= n;
        if (k == 0) {
            return head;
        }
        ListNode fast = head;
        for (int i = 0; i < k; i++) {
            fast = fast.next; // fast is k nodes ahead
        }
        ListNode slow = head;
        while (fast.next != null) { // when fast is the last node, slow is the new tail
            fast = fast.next;
            slow = slow.next;
        }
        ListNode newHead = slow.next;
        slow.next = null;
        fast.next = head; // the old tail continues with the old head
        return newHead;
    }
}
