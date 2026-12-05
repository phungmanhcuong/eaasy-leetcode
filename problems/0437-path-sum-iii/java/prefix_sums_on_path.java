class Solution {
    private final Map<Long, Integer> seen = new HashMap<>(); // prefix sum -> how many ancestors (root path) have it
    private int target;

    public int pathSum(TreeNode root, int targetSum) {
        target = targetSum;
        seen.put(0L, 1); // the empty prefix: a path may start at the root
        return count(root, 0L);
    }

    private int count(TreeNode node, long prefix) {
        if (node == null) {
            return 0;
        }
        prefix += node.val; // sum from the root down to this node
        // a path ending here with the right sum starts just below an ancestor whose prefix is prefix - target
        int res = seen.getOrDefault(prefix - target, 0);
        seen.merge(prefix, 1, Integer::sum);
        res += count(node.left, prefix) + count(node.right, prefix);
        seen.merge(prefix, -1, Integer::sum); // leaving the node: its prefix is no longer on the path
        return res;
    }
}
