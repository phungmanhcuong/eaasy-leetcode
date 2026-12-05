class Solution {
    public ListNode middleNode(ListNode head) {
        int n = 0;
        for (ListNode node = head; node != null; node = node.next) {
            n++;
        }
        ListNode node = head;
        for (int i = 0; i < n / 2; i++) {
            node = node.next;
        }
        return node;
    }
}
