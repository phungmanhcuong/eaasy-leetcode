class Adapter {
    /** args: [tree in level order, value of p, value of q]. Returns the value of the node the solution returns. */
    static Object run(List<Object> args) {
        List<?> vals = (List<?>) args.get(0);
        Map<Integer, TreeNode> byVal = new HashMap<>();
        TreeNode root = null;
        if (!vals.isEmpty() && vals.get(0) != null) {
            root = new TreeNode((Integer) vals.get(0));
            byVal.put(root.val, root);
            Deque<TreeNode> queue = new ArrayDeque<>();
            queue.add(root);
            int i = 1;
            while (!queue.isEmpty() && i < vals.size()) {
                TreeNode node = queue.poll();
                if (vals.get(i) != null) {
                    node.left = new TreeNode((Integer) vals.get(i));
                    byVal.put(node.left.val, node.left);
                    queue.add(node.left);
                }
                i++;
                if (i < vals.size() && vals.get(i) != null) {
                    node.right = new TreeNode((Integer) vals.get(i));
                    byVal.put(node.right.val, node.right);
                    queue.add(node.right);
                }
                i++;
            }
        }
        TreeNode res = new Solution().lowestCommonAncestor(root, byVal.get((Integer) args.get(1)), byVal.get((Integer) args.get(2)));
        return res == null ? null : res.val;
    }
}
