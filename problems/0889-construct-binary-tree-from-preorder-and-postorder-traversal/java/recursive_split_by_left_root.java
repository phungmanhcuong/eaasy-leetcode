class Solution {
    private int[] pre;
    private final Map<Integer, Integer> postIndex = new HashMap<>();

    public TreeNode constructFromPrePost(int[] preorder, int[] postorder) {
        pre = preorder;
        for (int i = 0; i < postorder.length; i++) {
            postIndex.put(postorder[i], i);
        }
        return build(0, 0, pre.length);
    }

    /** Builds the subtree whose preorder starts at preLo and whose postorder starts at postLo, with `size` nodes. */
    private TreeNode build(int preLo, int postLo, int size) {
        if (size == 0) {
            return null;
        }
        TreeNode node = new TreeNode(pre[preLo]);
        if (size == 1) {
            return node;
        }
        // pre[preLo + 1] is the root of the left subtree; in postorder it is that subtree's last value
        int leftSize = postIndex.get(pre[preLo + 1]) - postLo + 1;
        node.left = build(preLo + 1, postLo, leftSize);
        node.right = build(preLo + 1 + leftSize, postLo + leftSize, size - 1 - leftSize);
        return node;
    }
}
