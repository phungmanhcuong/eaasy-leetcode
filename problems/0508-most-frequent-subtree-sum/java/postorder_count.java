class Solution {
    private final Map<Integer, Integer> count = new HashMap<>(); // subtree sum -> how many subtrees have it
    private int best = 0;

    public int[] findFrequentTreeSum(TreeNode root) {
        sum(root);
        List<Integer> res = new ArrayList<>();
        for (Map.Entry<Integer, Integer> e : count.entrySet()) {
            if (e.getValue() == best) {
                res.add(e.getKey());
            }
        }
        int[] out = new int[res.size()];
        for (int i = 0; i < out.length; i++) {
            out[i] = res.get(i);
        }
        return out;
    }

    private int sum(TreeNode node) {
        if (node == null) {
            return 0;
        }
        int total = node.val + sum(node.left) + sum(node.right); // children first, then this node
        best = Math.max(best, count.merge(total, 1, Integer::sum));
        return total;
    }
}
