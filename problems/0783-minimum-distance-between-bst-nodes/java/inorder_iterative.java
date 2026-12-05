class Solution {
    public int minDiffInBST(TreeNode root) {
        int best = Integer.MAX_VALUE;
        Integer prev = null;
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode node = root;
        while (node != null || !stack.isEmpty()) {
            while (node != null) { // go as far left as possible
                stack.push(node);
                node = node.left;
            }
            node = stack.pop();
            if (prev != null) {
                best = Math.min(best, node.val - prev);
            }
            prev = node.val;
            node = node.right;
        }
        return best;
    }
}
