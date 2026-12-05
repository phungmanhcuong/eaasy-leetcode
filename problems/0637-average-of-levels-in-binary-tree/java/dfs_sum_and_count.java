class Solution {
    private final List<Long> sums = new ArrayList<>();
    private final List<Integer> counts = new ArrayList<>();

    public List<Double> averageOfLevels(TreeNode root) {
        visit(root, 0);
        List<Double> res = new ArrayList<>();
        for (int d = 0; d < sums.size(); d++) {
            res.add((double) sums.get(d) / counts.get(d));
        }
        return res;
    }

    private void visit(TreeNode node, int depth) {
        if (node == null) {
            return;
        }
        if (depth == sums.size()) { // the first node seen at this depth
            sums.add(0L);
            counts.add(0);
        }
        sums.set(depth, sums.get(depth) + node.val);
        counts.set(depth, counts.get(depth) + 1);
        visit(node.left, depth + 1);
        visit(node.right, depth + 1);
    }
}
