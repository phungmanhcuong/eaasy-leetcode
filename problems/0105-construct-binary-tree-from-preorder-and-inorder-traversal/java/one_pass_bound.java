class Solution {
    private int pre = 0; // next unused position in preorder
    private int in = 0; // next unused position in inorder
    private int[] preorder;
    private int[] inorder;

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        this.preorder = preorder;
        this.inorder = inorder;
        return build(Long.MAX_VALUE);
    }

    /** Builds a subtree that ends when inorder reaches the value `stop` (an ancestor's value). */
    private TreeNode build(long stop) {
        if (in == inorder.length || inorder[in] == stop) {
            return null; // this subtree is empty
        }
        TreeNode root = new TreeNode(preorder[pre++]);
        root.left = build(root.val); // the left subtree ends where inorder shows this root
        in++; // step over the root in inorder
        root.right = build(stop); // the right subtree ends where the parent's subtree ends
        return root;
    }
}
