class Solution {
    public int[] treeQueries(TreeNode root, int[] queries) {
        Map<Integer, Integer> depth = new HashMap<>();
        Map<Integer, Integer> height = new HashMap<>(); // edges from the node down to its deepest leaf
        List<TreeNode> order = new ArrayList<>(); // parents before children
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        depth.put(root.val, 0);
        while (!stack.isEmpty()) {
            TreeNode v = stack.pop();
            order.add(v);
            for (TreeNode c : new TreeNode[] {v.left, v.right}) {
                if (c != null) {
                    depth.put(c.val, depth.get(v.val) + 1);
                    stack.push(c);
                }
            }
        }
        for (int i = order.size() - 1; i >= 0; i--) { // children before parents
            TreeNode v = order.get(i);
            int h = 0;
            if (v.left != null) {
                h = Math.max(h, height.get(v.left.val) + 1);
            }
            if (v.right != null) {
                h = Math.max(h, height.get(v.right.val) + 1);
            }
            height.put(v.val, h);
        }
        Map<Integer, int[]> top = new HashMap<>(); // depth -> {best, second best} of depth + height
        for (TreeNode v : order) {
            int d = depth.get(v.val);
            int through = d + height.get(v.val); // the longest root path through v
            int[] t = top.computeIfAbsent(d, k -> new int[] {-1, -1});
            if (through > t[0]) {
                t[1] = t[0];
                t[0] = through;
            } else if (through > t[1]) {
                t[1] = through;
            }
        }
        int[] res = new int[queries.length];
        for (int q = 0; q < queries.length; q++) {
            int v = queries[q];
            int d = depth.get(v);
            int[] t = top.get(d);
            int other = t[0] == d + height.get(v) ? t[1] : t[0]; // the best path not through v
            res[q] = other >= 0 ? other : d - 1; // nobody else at this depth: the parent is now deepest
        }
        return res;
    }
}
