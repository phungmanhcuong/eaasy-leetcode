class Solution {
    private ListNode cur; // the next list node to turn into a tree node

    public TreeNode sortedListToBST(ListNode head) {
        int n = 0;
        for (ListNode node = head; node != null; node = node.next) {
            n++;
        }
        cur = head;
        return build(n);
    }

    /** Builds a balanced tree from the next `size` list nodes, consuming them in order. */
    private TreeNode build(int size) {
        if (size == 0) {
            return null;
        }
        TreeNode left = build(size / 2); // the first half of the values: built first, as in inorder
        TreeNode root = new TreeNode(cur.val); // the list has now reached this subtree's root
        cur = cur.next;
        root.left = left;
        root.right = build(size - size / 2 - 1);
        return root;
    }
}
