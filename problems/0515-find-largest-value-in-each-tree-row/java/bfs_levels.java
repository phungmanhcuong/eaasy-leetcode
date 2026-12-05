class Solution {
    public List<Integer> largestValues(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        if (root == null) {
            return res;
        }
        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            int best = Integer.MIN_VALUE;
            for (int size = queue.size(); size > 0; size--) { // exactly the nodes of one level
                TreeNode node = queue.poll();
                best = Math.max(best, node.val);
                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
            }
            res.add(best);
        }
        return res;
    }
}
