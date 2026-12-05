class Solution {
    private int[] postorder;
    private final Map<Integer, Integer> inorderIndex = new HashMap<>();
    private int next; // position in postorder of the next root to place, moving right to left

    public TreeNode buildTree(int[] inorder, int[] postorder) {
        this.postorder = postorder;
        next = postorder.length - 1;
        for (int i = 0; i < inorder.length; i++) {
            inorderIndex.put(inorder[i], i);
        }
        return build(0, inorder.length - 1);
    }

    private TreeNode build(int lo, int hi) {
        if (lo > hi) {
            return null;
        }
        TreeNode root = new TreeNode(postorder[next--]); // postorder ends with the root
        int mid = inorderIndex.get(root.val);
        root.right = build(mid + 1, hi); // read backwards, the RIGHT subtree comes first
        root.left = build(lo, mid - 1);
        return root;
    }
}
