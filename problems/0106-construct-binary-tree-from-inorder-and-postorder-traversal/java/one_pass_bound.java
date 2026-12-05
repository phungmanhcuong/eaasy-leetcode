class Solution {
    private int post; // next unused position in postorder, moving right to left
    private int in; // next unused position in inorder, moving right to left
    private int[] inorder;
    private int[] postorder;

    public TreeNode buildTree(int[] inorder, int[] postorder) {
        this.inorder = inorder;
        this.postorder = postorder;
        post = postorder.length - 1;
        in = inorder.length - 1;
        return build(Long.MAX_VALUE);
    }

    /** Builds a subtree that ends when inorder (read backwards) reaches the value `stop`. */
    private TreeNode build(long stop) {
        if (in < 0 || inorder[in] == stop) {
            return null;
        }
        TreeNode root = new TreeNode(postorder[post--]);
        root.right = build(root.val);
        in--; // step over the root in inorder
        root.left = build(stop);
        return root;
    }
}
