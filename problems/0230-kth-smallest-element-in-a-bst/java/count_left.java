class Solution {
    public int kthSmallest(TreeNode root, int k) {
        int left = count(root.left); // how many values are smaller than the root
        if (k <= left) {
            return kthSmallest(root.left, k);
        }
        if (k == left + 1) {
            return root.val;
        }
        return kthSmallest(root.right, k - left - 1); // skip the left subtree and the root
    }

    private int count(TreeNode node) {
        return node == null ? 0 : 1 + count(node.left) + count(node.right);
    }
}
