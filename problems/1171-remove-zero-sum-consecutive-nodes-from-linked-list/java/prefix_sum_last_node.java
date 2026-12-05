class Solution {
    public ListNode removeZeroSumSublists(ListNode head) {
        ListNode dummy = new ListNode(0, head);
        Map<Integer, ListNode> last = new HashMap<>(); // prefix sum -> the last node at which it occurs
        int prefix = 0;
        for (ListNode node = dummy; node != null; node = node.next) {
            prefix += node.val;
            last.put(prefix, node);
        }
        prefix = 0;
        for (ListNode node = dummy; node != null; node = node.next) {
            prefix += node.val;
            // everything up to the last node with the same prefix sum adds up to zero: jump over it
            node.next = last.get(prefix).next;
        }
        return dummy.next;
    }
}
