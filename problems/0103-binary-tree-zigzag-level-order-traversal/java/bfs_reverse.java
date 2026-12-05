class Solution {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        if (root == null) {
            return res;
        }
        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        boolean leftToRight = true;
        while (!queue.isEmpty()) {
            int size = queue.size();
            Integer[] level = new Integer[size];
            for (int k = 0; k < size; k++) {
                TreeNode node = queue.poll(); // the walk itself always goes left to right
                level[leftToRight ? k : size - 1 - k] = node.val; // only the output position alternates
                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
            }
            res.add(Arrays.asList(level));
            leftToRight = !leftToRight;
        }
        return res;
    }
}
