class Solution {
    public TreeNode bstToGst(TreeNode root) {
        int sum = 0; // total of all values larger than or equal to the current node's
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode node = root;
        while (node != null || !stack.isEmpty()) {
            while (node != null) {
                stack.push(node);
                node = node.right; // larger values first
            }
            node = stack.pop();
            sum += node.val;
            node.val = sum;
            node = node.left;
        }
        return root;
    }
}
