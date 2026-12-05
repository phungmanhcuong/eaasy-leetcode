class Solution {
    public boolean isValidBST(TreeNode root) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode node = root;
        TreeNode prev = null; // the node visited just before, in inorder
        while (node != null || !stack.isEmpty()) {
            while (node != null) {
                stack.push(node);
                node = node.left;
            }
            node = stack.pop();
            if (prev != null && node.val <= prev.val) {
                return false; // the inorder sequence must rise strictly
            }
            prev = node;
            node = node.right;
        }
        return true;
    }
}
