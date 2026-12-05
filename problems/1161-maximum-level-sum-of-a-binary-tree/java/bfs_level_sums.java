class Solution {
    public int maxLevelSum(TreeNode root) {
        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        int bestLevel = 1;
        long bestSum = Long.MIN_VALUE;
        for (int level = 1; !queue.isEmpty(); level++) {
            long sum = 0;
            for (int k = queue.size(); k > 0; k--) { // exactly the nodes of this level
                TreeNode node = queue.poll();
                sum += node.val;
                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
            }
            if (sum > bestSum) { // strict: on a tie the smaller level stays
                bestSum = sum;
                bestLevel = level;
            }
        }
        return bestLevel;
    }
}
