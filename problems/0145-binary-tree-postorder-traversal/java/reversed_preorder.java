class Solution {
    public List<Integer> postorderTraversal(TreeNode root) {
        LinkedList<Integer> res = new LinkedList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        if (root != null) {
            stack.push(root);
        }
        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            res.addFirst(node.val); // building the list from the back reverses "node, right, left"
            if (node.left != null) {
                stack.push(node.left); // pushed first, so the RIGHT subtree is handled first
            }
            if (node.right != null) {
                stack.push(node.right);
            }
        }
        return res;
    }
}
