class Solution {
    private List<TreeNode>[][] memo;

    @SuppressWarnings("unchecked")
    public List<TreeNode> generateTrees(int n) {
        memo = new List[n + 2][n + 2];
        return build(1, n);
    }

    private List<TreeNode> build(int lo, int hi) {
        if (memo[lo][hi] != null) {
            return memo[lo][hi];
        }
        List<TreeNode> res = new ArrayList<>();
        if (lo > hi) {
            res.add(null);
        } else {
            for (int root = lo; root <= hi; root++) {
                for (TreeNode left : build(lo, root - 1)) {
                    for (TreeNode right : build(root + 1, hi)) {
                        res.add(new TreeNode(root, left, right)); // subtrees are shared between results
                    }
                }
            }
        }
        memo[lo][hi] = res;
        return res;
    }
}
