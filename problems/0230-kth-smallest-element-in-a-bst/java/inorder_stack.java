class Solution {
    public int kthSmallest(TreeNode root, int k) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode node = root;
        while (true) {
            while (node != null) { // go left as far as possible
                stack.push(node);
                node = node.left;
            }
            node = stack.pop(); // the next value in ascending order
            if (--k == 0) {
                return node.val;
            }
            node = node.right;
        }
    }
}
