class Solution {
    public boolean isSubPath(ListNode head, TreeNode root) {
        if (root == null) {
            return false;
        }
        // start here, or somewhere in the left subtree, or somewhere in the right subtree
        return matchFrom(head, root) || isSubPath(head, root.left) || isSubPath(head, root.right);
    }

    /** Does the list, starting at `list`, follow a downward path starting exactly at `node`? */
    private boolean matchFrom(ListNode list, TreeNode node) {
        if (list == null) {
            return true; // the whole list was matched
        }
        if (node == null || node.val != list.val) {
            return false;
        }
        return matchFrom(list.next, node.left) || matchFrom(list.next, node.right);
    }
}
