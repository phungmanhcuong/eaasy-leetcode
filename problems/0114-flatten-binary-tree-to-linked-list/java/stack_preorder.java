class Solution {
    public void flatten(TreeNode root) {
        if (root == null) {
            return;
        }
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        TreeNode prev = null; // the node placed just before
        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            if (node.right != null) {
                stack.push(node.right); // right is pushed first, so left is handled first
            }
            if (node.left != null) {
                stack.push(node.left);
            }
            if (prev != null) {
                prev.right = node;
                prev.left = null;
            }
            prev = node;
        }
    }
}
