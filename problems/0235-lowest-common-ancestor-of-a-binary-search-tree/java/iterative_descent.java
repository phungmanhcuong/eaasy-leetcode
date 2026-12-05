class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        TreeNode node = root;
        while (true) {
            if (p.val < node.val && q.val < node.val) {
                node = node.left; // both targets are smaller: the answer is in the left subtree
            } else if (p.val > node.val && q.val > node.val) {
                node = node.right; // both are larger
            } else {
                return node; // they split here, or one of them is this node
            }
        }
    }
}
