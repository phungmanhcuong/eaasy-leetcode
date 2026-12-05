class Solution {
    private final Map<Integer, Integer> count = new HashMap<>();

    public int[] findMode(TreeNode root) {
        visit(root);
        int best = 0;
        for (int c : count.values()) {
            best = Math.max(best, c);
        }
        List<Integer> modes = new ArrayList<>();
        for (Map.Entry<Integer, Integer> e : count.entrySet()) {
            if (e.getValue() == best) {
                modes.add(e.getKey());
            }
        }
        int[] res = new int[modes.size()];
        for (int i = 0; i < res.length; i++) {
            res[i] = modes.get(i);
        }
        return res;
    }

    private void visit(TreeNode node) {
        if (node != null) {
            count.merge(node.val, 1, Integer::sum);
            visit(node.left);
            visit(node.right);
        }
    }
}
