class Adapter {
    /** args: [tree in level order, value of the target node]. Checks that the answer is a node of the clone. */
    static Object run(List<Object> args) {
        List<?> vals = (List<?>) args.get(0);
        Map<Integer, TreeNode> originalByVal = new HashMap<>();
        TreeNode original = build(vals, originalByVal);
        Map<Integer, TreeNode> clonedByVal = new HashMap<>();
        TreeNode cloned = build(vals, clonedByVal);
        int targetVal = ((Number) args.get(1)).intValue();
        TreeNode res = new Solution().getTargetCopy(original, cloned, originalByVal.get(targetVal));
        if (res == null) {
            return null;
        }
        if (clonedByVal.get(res.val) != res) {
            return "returned a node that is not from the cloned tree";
        }
        return res.val;
    }

    private static TreeNode build(List<?> vals, Map<Integer, TreeNode> byVal) {
        if (vals.isEmpty() || vals.get(0) == null) {
            return null;
        }
        TreeNode root = new TreeNode(((Number) vals.get(0)).intValue());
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
        return root;
    }
}
