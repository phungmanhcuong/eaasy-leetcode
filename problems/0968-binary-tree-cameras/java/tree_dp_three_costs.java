class Solution {
    private static final int INF = 1_000_000;

    public int minCameraCover(TreeNode root) {
        int[] res = solve(root);
        return Math.min(res[0], res[1]); // the root cannot wait for a parent
    }

    /**
     * Costs for the subtree of node, all nodes below it covered:
     * [0] a camera on node; [1] node covered by a child's camera; [2] node not covered (the parent must do it).
     */
    private int[] solve(TreeNode node) {
        if (node == null) {
            return new int[] {INF, 0, 0}; // nothing to cover; a camera here is impossible
        }
        int[] l = solve(node.left);
        int[] r = solve(node.right);
        int minL = Math.min(l[0], l[1]);
        int minR = Math.min(r[0], r[1]);
        int camera = 1 + Math.min(minL, l[2]) + Math.min(minR, r[2]); // children may be in any state
        int covered = Math.min(l[0] + minR, r[0] + minL); // at least one child has a camera
        int waiting = l[1] + r[1]; // children covered from below, without a camera
        return new int[] {camera, covered, waiting};
    }
}
