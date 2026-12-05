class Solution {
    public int countNodes(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int depth = 0; // number of edges from the root down to the last level
        for (TreeNode node = root.left; node != null; node = node.left) {
            depth++;
        }
        if (depth == 0) {
            return 1;
        }
        // the last level has positions 0 .. 2^depth - 1; find the last one that holds a node
        int lo = 0;
        int hi = (1 << depth) - 1;
        while (lo < hi) {
            int mid = (lo + hi + 1) >>> 1;
            if (exists(root, depth, mid)) {
                lo = mid;
            } else {
                hi = mid - 1;
            }
        }
        return (1 << depth) - 1 + lo + 1; // all upper levels + the nodes of the last level
    }

    /** Is there a node at position `index` of the last level? The bits of index spell the path from the root. */
    private boolean exists(TreeNode node, int depth, int index) {
        for (int bit = depth - 1; bit >= 0 && node != null; bit--) {
            node = (index >> bit & 1) == 0 ? node.left : node.right;
        }
        return node != null;
    }
}
