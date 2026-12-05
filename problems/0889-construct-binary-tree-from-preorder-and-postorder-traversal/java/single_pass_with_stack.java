class Solution {
    public TreeNode constructFromPrePost(int[] preorder, int[] postorder) {
        Deque<TreeNode> stack = new ArrayDeque<>(); // the path from the root to the node being built
        TreeNode root = new TreeNode(preorder[0]);
        stack.push(root);
        int post = 0; // next postorder value waiting to be completed
        for (int i = 1; i < preorder.length; i++) {
            TreeNode node = new TreeNode(preorder[i]);
            while (stack.peek().val == postorder[post]) {
                stack.pop(); // that subtree is complete: postorder lists a node after all its descendants
                post++;
            }
            TreeNode parent = stack.peek();
            if (parent.left == null) {
                parent.left = node;
            } else {
                parent.right = node;
            }
            stack.push(node);
        }
        return root;
    }
}
