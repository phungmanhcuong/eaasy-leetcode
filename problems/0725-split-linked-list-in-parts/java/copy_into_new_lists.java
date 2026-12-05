class Solution {
    public ListNode[] splitListToParts(ListNode head, int k) {
        int n = 0;
        for (ListNode node = head; node != null; node = node.next) {
            n++;
        }
        int base = n / k;
        int extra = n % k;
        ListNode[] parts = new ListNode[k];
        ListNode node = head;
        for (int i = 0; i < k; i++) {
            ListNode dummy = new ListNode(0);
            ListNode tail = dummy;
            int size = base + (i < extra ? 1 : 0);
            for (int j = 0; j < size; j++) {
                tail.next = new ListNode(node.val); // the input list is left untouched
                tail = tail.next;
                node = node.next;
            }
            parts[i] = dummy.next;
        }
        return parts;
    }
}
