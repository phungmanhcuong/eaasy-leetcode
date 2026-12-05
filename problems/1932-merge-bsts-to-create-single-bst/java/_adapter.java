class Adapter {
    /** args: [list of small trees in level order]. Returns the merged tree in level order, or null. */
    static Object run(List<Object> args) {
        List<?> raw = (List<?>) args.get(0);
        List<TreeNode> trees = new ArrayList<>();
        for (Object t : raw) {
            trees.add(build((List<?>) t));
        }
        TreeNode root = new Solution().canMerge(trees);
        if (root == null) {
            return null;
        }
        List<Object> out = new ArrayList<>();
        Deque<TreeNode> queue = new ArrayDeque<>();
        List<TreeNode> level = new ArrayList<>();
        level.add(root);
        while (!level.isEmpty()) { // level order with nulls for missing children
            List<TreeNode> next = new ArrayList<>();
            for (TreeNode node : level) {
                if (node == null) {
                    out.add(null);
                } else {
                    out.add(node.val);
                    next.add(node.left);
                    next.add(node.right);
                }
            }
            boolean any = false;
            for (TreeNode t : next) {
                any |= t != null;
            }
            level = any ? next : new ArrayList<>();
        }
        while (!out.isEmpty() && out.get(out.size() - 1) == null) {
            out.remove(out.size() - 1); // no trailing nulls
        }
        return out;
    }

    private static TreeNode build(List<?> vals) {
        TreeNode root = new TreeNode(((Number) vals.get(0)).intValue());
        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        int i = 1;
        while (!queue.isEmpty() && i < vals.size()) {
            TreeNode node = queue.poll();
            if (vals.get(i) != null) {
                node.left = new TreeNode(((Number) vals.get(i)).intValue());
                queue.add(node.left);
            }
            i++;
            if (i < vals.size() && vals.get(i) != null) {
                node.right = new TreeNode(((Number) vals.get(i)).intValue());
                queue.add(node.right);
            }
            i++;
        }
        return root;
    }
}
