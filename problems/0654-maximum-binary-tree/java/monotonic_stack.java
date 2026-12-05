class Solution {
    public TreeNode constructMaximumBinaryTree(int[] nums) {
        Deque<TreeNode> stack = new ArrayDeque<>(); // values decrease from bottom to top
        for (int x : nums) {
            TreeNode node = new TreeNode(x);
            while (!stack.isEmpty() && stack.peek().val < x) {
                node.left = stack.pop(); // the last (largest) smaller element popped ends up as the left child
            }
            if (!stack.isEmpty()) {
                stack.peek().right = node; // x lies to the right of a larger element: its right child (for now)
            }
            stack.push(node);
        }
        TreeNode root = null;
        while (!stack.isEmpty()) {
            root = stack.pop(); // the bottom of the stack is the maximum
        }
        return root;
    }
}
