class Solution {
    public int sumOfLeftLeaves(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int sum = 0;
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            TreeNode left = node.left;
            if (left != null) {
                if (left.left == null && left.right == null) {
                    sum += left.val; // decided from the parent's side: the left child is a leaf
                } else {
                    stack.push(left);
                }
            }
            if (node.right != null) {
                stack.push(node.right);
            }
        }
        return sum;
    }
}
