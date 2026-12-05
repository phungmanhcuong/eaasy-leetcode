class Solution {
    private final List<Integer> sizes = new ArrayList<>();

    public int kthLargestPerfectSubtree(TreeNode root, int k) {
        height(root);
        sizes.sort(Collections.reverseOrder());
        return k <= sizes.size() ? sizes.get(k - 1) : -1;
    }

    /** Height of the subtree if it is perfect, otherwise -1 (an empty tree has height 0). */
    private int height(TreeNode node) {
        if (node == null) {
            return 0;
        }
        int l = height(node.left);
        int r = height(node.right);
        if (l < 0 || r < 0 || l != r) {
            return -1; // not perfect
        }
        sizes.add((1 << (l + 1)) - 1); // a perfect subtree of height l + 1
        return l + 1;
    }
}
