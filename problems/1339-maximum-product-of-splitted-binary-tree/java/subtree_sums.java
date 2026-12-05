class Solution {
    public int maxProduct(TreeNode root) {
        List<Long> sums = new ArrayList<>();
        long total = collect(root, sums);
        long best = 0;
        for (long s : sums) {
            best = Math.max(best, s * (total - s)); // cut the edge above this subtree
        }
        return (int) (best % 1_000_000_007); // only now: the modulus would spoil the comparison
    }

    /** Sum of the subtree; every subtree sum is also added to `sums`. */
    private long collect(TreeNode node, List<Long> sums) {
        if (node == null) {
            return 0;
        }
        long s = node.val + collect(node.left, sums) + collect(node.right, sums);
        sums.add(s);
        return s;
    }
}
