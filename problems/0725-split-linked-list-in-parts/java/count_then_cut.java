class Solution {
    public ListNode[] splitListToParts(ListNode head, int k) {
        int n = 0;
        for (ListNode node = head; node != null; node = node.next) {
            n++;
        }
        int base = n / k; // every part has at least this many nodes
        int extra = n % k; // the first `extra` parts have one more
        ListNode[] parts = new ListNode[k];
        ListNode node = head;
        for (int i = 0; i < k && node != null; i++) {
            parts[i] = node;
            int size = base + (i < extra ? 1 : 0);
            for (int j = 1; j < size; j++) {
                node = node.next; // walk to the last node of this part
            }
            ListNode next = node.next;
            node.next = null; // cut
            node = next;
        }
        return parts;
    }
}
