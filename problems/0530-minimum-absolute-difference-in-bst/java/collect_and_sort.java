class Solution {
    public int getMinimumDifference(TreeNode root) {
        List<Integer> values = new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            values.add(node.val);
            if (node.left != null) {
                stack.push(node.left);
            }
            if (node.right != null) {
                stack.push(node.right);
            }
        }
        Collections.sort(values);
        int best = Integer.MAX_VALUE;
        for (int i = 1; i < values.size(); i++) {
            best = Math.min(best, values.get(i) - values.get(i - 1));
        }
        return best;
    }
}
