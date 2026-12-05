class Solution {
    public TreeNode insertIntoMaxTree(TreeNode root, int val) {
        TreeNode node = new TreeNode(val);
        if (root == null || root.val < val) {
            node.left = root; // the new value is the maximum: everything else lies to its left
            return node;
        }
        TreeNode cur = root;
        while (cur.right != null && cur.right.val > val) {
            cur = cur.right; // larger values stay above the new one
        }
        node.left = cur.right; // the smaller rest of the spine comes before val in the array
        cur.right = node;
        return root;
    }
}
