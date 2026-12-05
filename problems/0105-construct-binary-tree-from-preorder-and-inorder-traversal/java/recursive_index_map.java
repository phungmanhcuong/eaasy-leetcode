class Solution {
    private int[] preorder;
    private final Map<Integer, Integer> inorderIndex = new HashMap<>();
    private int next = 0; // position in preorder of the next root to place

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        this.preorder = preorder;
        for (int i = 0; i < inorder.length; i++) {
            inorderIndex.put(inorder[i], i);
        }
        return build(0, inorder.length - 1);
    }

    /** Builds the subtree whose nodes are inorder[lo..hi]. */
    private TreeNode build(int lo, int hi) {
        if (lo > hi) {
            return null;
        }
        TreeNode root = new TreeNode(preorder[next++]); // preorder gives the root of this range
        int mid = inorderIndex.get(root.val); // inorder splits the rest into left and right
        root.left = build(lo, mid - 1); // the left subtree comes first in preorder
        root.right = build(mid + 1, hi);
        return root;
    }
}
