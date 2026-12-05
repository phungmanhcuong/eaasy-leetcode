class Solution {
    private final List<Integer> res = new ArrayList<>();
    private TreeNode target;
    private int k;

    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        this.target = target;
        this.k = k;
        locate(root);
        return res;
    }

    /** Distance from node to the target if the target is in node's subtree, otherwise -1. */
    private int locate(TreeNode node) {
        if (node == null) {
            return -1;
        }
        if (node == target) {
            collect(node, k); // everything below the target
            return 0;
        }
        int left = locate(node.left);
        if (left >= 0) { // the target is in the left subtree, left + 1 edges away
            if (left + 1 == k) {
                res.add(node.val);
            } else {
                collect(node.right, k - left - 2); // go over this node into the other subtree
            }
            return left + 1;
        }
        int right = locate(node.right);
        if (right >= 0) {
            if (right + 1 == k) {
                res.add(node.val);
            } else {
                collect(node.left, k - right - 2);
            }
            return right + 1;
        }
        return -1;
    }

    /** Adds every node exactly `depth` edges below `node` (node itself for depth 0). */
    private void collect(TreeNode node, int depth) {
        if (node == null || depth < 0) {
            return;
        }
        if (depth == 0) {
            res.add(node.val);
            return;
        }
        collect(node.left, depth - 1);
        collect(node.right, depth - 1);
    }
}
