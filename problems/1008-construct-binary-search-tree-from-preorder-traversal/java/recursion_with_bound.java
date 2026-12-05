class Solution {
    private int index;
    private int[] preorder;

    public TreeNode bstFromPreorder(int[] preorder) {
        this.preorder = preorder;
        index = 0;
        return build(Integer.MAX_VALUE);
    }

    /** Builds the subtree whose values must all be smaller than `bound`. */
    private TreeNode build(int bound) {
        if (index == preorder.length || preorder[index] > bound) {
            return null; // the next value belongs to an ancestor's right side
        }
        TreeNode node = new TreeNode(preorder[index++]);
        node.left = build(node.val); // everything smaller than this node
        node.right = build(bound); // larger than the node, still below the inherited bound
        return node;
    }
}
