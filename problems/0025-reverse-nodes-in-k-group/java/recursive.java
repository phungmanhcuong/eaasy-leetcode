class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode node = head;
        for (int i = 0; i < k; i++) {
            if (node == null) {
                return head; // fewer than k nodes: leave them
            }
            node = node.next;
        }
        // node is the first node after this group; reverse the group onto the processed rest
        ListNode prev = reverseKGroup(node, k);
        ListNode cur = head;
        for (int i = 0; i < k; i++) {
            ListNode next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;
        }
        return prev;
    }
}
