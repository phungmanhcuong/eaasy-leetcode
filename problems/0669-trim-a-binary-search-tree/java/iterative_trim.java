class Solution {
    public TreeNode trimBST(TreeNode root, int low, int high) {
        // 1. find a root that lies inside the range
        while (root != null && (root.val < low || root.val > high)) {
            root = root.val < low ? root.right : root.left;
        }
        // 2. left border: every node on it is >= low, so only left children can be too small
        for (TreeNode node = root; node != null; node = node.left) {
            while (node.left != null && node.left.val < low) {
                node.left = node.left.right; // drop the small child and its left subtree
            }
        }
        // 3. right border, mirrored
        for (TreeNode node = root; node != null; node = node.right) {
            while (node.right != null && node.right.val > high) {
                node.right = node.right.left;
            }
        }
        return root;
    }
}
