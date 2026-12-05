class Adapter {
    /**
     * args: [grid]. Returns the tree in a nested form: a leaf is 0 or 1, an inner node is
     * [topLeft, topRight, bottomLeft, bottomRight]. A tree that is not fully merged therefore differs from the answer.
     */
    static Object run(List<Object> args) {
        List<?> rows = (List<?>) args.get(0);
        int n = rows.size();
        int[][] grid = new int[n][n];
        for (int r = 0; r < n; r++) {
            List<?> row = (List<?>) rows.get(r);
            for (int c = 0; c < n; c++) {
                grid[r][c] = ((Number) row.get(c)).intValue();
            }
        }
        return nested(new Solution().construct(grid));
    }

    static Object nested(Node node) {
        if (node == null) {
            return "null node";
        }
        if (node.isLeaf) {
            return node.val ? 1 : 0;
        }
        List<Object> out = new ArrayList<>();
        out.add(nested(node.topLeft));
        out.add(nested(node.topRight));
        out.add(nested(node.bottomLeft));
        out.add(nested(node.bottomRight));
        return out;
    }
}
