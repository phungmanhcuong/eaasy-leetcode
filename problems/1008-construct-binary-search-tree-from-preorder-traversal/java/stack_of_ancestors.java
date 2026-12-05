class Solution {
    public TreeNode bstFromPreorder(int[] preorder) {
        TreeNode root = new TreeNode(preorder[0]);
        Deque<TreeNode> stack = new ArrayDeque<>(); // nodes whose right child is still open, values decreasing
        stack.push(root);
        for (int i = 1; i < preorder.length; i++) {
            TreeNode node = new TreeNode(preorder[i]);
            if (node.val < stack.peek().val) {
                stack.peek().left = node; // smaller than the last node: its left child
            } else {
                TreeNode parent = stack.pop();
                while (!stack.isEmpty() && stack.peek().val < node.val) {
                    parent = stack.pop(); // the last ancestor smaller than the value
                }
                parent.right = node;
            }
            stack.push(node);
        }
        return root;
    }
}
