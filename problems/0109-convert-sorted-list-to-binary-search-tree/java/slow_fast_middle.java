class Solution {
    public TreeNode sortedListToBST(ListNode head) {
        return build(head, null);
    }

    /** Builds a balanced tree from the nodes head (inclusive) up to end (exclusive). */
    private TreeNode build(ListNode head, ListNode end) {
        if (head == end) {
            return null;
        }
        ListNode slow = head;
        ListNode fast = head;
        while (fast != end && fast.next != end) { // fast moves two steps for each step of slow
            slow = slow.next;
            fast = fast.next.next;
        }
        TreeNode root = new TreeNode(slow.val); // slow is the middle of the range
        root.left = build(head, slow);
        root.right = build(slow.next, end);
        return root;
    }
}
