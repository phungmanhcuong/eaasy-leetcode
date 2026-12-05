class Solution {
    private static final int NEEDS_COVER = 0;
    private static final int HAS_CAMERA = 1;
    private static final int COVERED = 2;
    private int cameras;

    public int minCameraCover(TreeNode root) {
        cameras = 0;
        if (visit(root) == NEEDS_COVER) {
            cameras++; // nobody above the root can cover it
        }
        return cameras;
    }

    private int visit(TreeNode node) {
        if (node == null) {
            return COVERED; // an absent child asks for nothing
        }
        int left = visit(node.left);
        int right = visit(node.right);
        if (left == NEEDS_COVER || right == NEEDS_COVER) {
            cameras++; // the last chance to cover that child
            return HAS_CAMERA;
        }
        if (left == HAS_CAMERA || right == HAS_CAMERA) {
            return COVERED;
        }
        return NEEDS_COVER; // leave it to the parent: a camera higher up covers more
    }
}
