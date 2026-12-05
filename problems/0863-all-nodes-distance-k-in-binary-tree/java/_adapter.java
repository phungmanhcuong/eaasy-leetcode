class Adapter {
    /** args: [tree in level order (distinct values), value of the target node, k]. */
    static Object run(List<Object> args) {
        List<?> vals = (List<?>) args.get(0);
        Map<Integer, TreeNode> byVal = new HashMap<>();
        TreeNode root = null;
        if (!vals.isEmpty() && vals.get(0) != null) {
            root = new TreeNode(((Number) vals.get(0)).intValue());
            byVal.put(root.val, root);
            Deque<TreeNode> queue = new ArrayDeque<>();
            queue.add(root);
            int i = 1;
            while (!queue.isEmpty() && i < vals.size()) {
                TreeNode node = queue.poll();
                if (vals.get(i) != null) {
                    node.left = new TreeNode(((Number) vals.get(i)).intValue());
                    byVal.put(node.left.val, node.left);
                    queue.add(node.left);
                }
                i++;
                if (i < vals.size() && vals.get(i) != null) {
                    node.right = new TreeNode(((Number) vals.get(i)).intValue());
                    byVal.put(node.right.val, node.right);
                    queue.add(node.right);
                }
                i++;
            }
        }
        TreeNode target = byVal.get(((Number) args.get(1)).intValue());
        return new Solution().distanceK(root, target, ((Number) args.get(2)).intValue());
    }
}
