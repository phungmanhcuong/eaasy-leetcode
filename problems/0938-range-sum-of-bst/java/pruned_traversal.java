class Solution {
    public int rangeSumBST(TreeNode root, int low, int high) {
        int sum = 0;
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            if (node.val >= low && node.val <= high) {
                sum += node.val;
            }
            if (node.left != null && node.val > low) {
                stack.push(node.left); // smaller values may still be in range
            }
            if (node.right != null && node.val < high) {
                stack.push(node.right); // larger values may still be in range
            }
        }
        return sum;
    }
}
