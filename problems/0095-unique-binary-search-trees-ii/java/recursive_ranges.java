class Solution {
    public List<TreeNode> generateTrees(int n) {
        return build(1, n);
    }

    /** Every search tree that holds exactly the keys lo..hi. */
    private List<TreeNode> build(int lo, int hi) {
        List<TreeNode> res = new ArrayList<>();
        if (lo > hi) {
            res.add(null); // one tree with no keys: the empty tree
            return res;
        }
        for (int root = lo; root <= hi; root++) {
            List<TreeNode> lefts = build(lo, root - 1); // smaller keys go left
            List<TreeNode> rights = build(root + 1, hi); // larger keys go right
            for (TreeNode left : lefts) {
                for (TreeNode right : rights) {
                    res.add(new TreeNode(root, left, right));
                }
            }
        }
        return res;
    }
}
