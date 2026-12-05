class Solution {
    public List<List<String>> printTree(TreeNode root) {
        // pass 1: the height, level by level
        int height = -1;
        Deque<TreeNode> level = new ArrayDeque<>();
        level.add(root);
        while (!level.isEmpty()) {
            height++;
            for (int i = level.size(); i > 0; i--) {
                TreeNode node = level.poll();
                if (node.left != null) {
                    level.add(node.left);
                }
                if (node.right != null) {
                    level.add(node.right);
                }
            }
        }
        int cols = (1 << (height + 1)) - 1;
        List<List<String>> grid = new ArrayList<>();
        for (int r = 0; r <= height; r++) {
            grid.add(new ArrayList<>(Collections.nCopies(cols, "")));
        }
        // pass 2: place the nodes, carrying each one's row and column
        Deque<TreeNode> nodes = new ArrayDeque<>();
        Deque<int[]> cells = new ArrayDeque<>();
        nodes.add(root);
        cells.add(new int[] {0, (cols - 1) / 2});
        while (!nodes.isEmpty()) {
            TreeNode node = nodes.poll();
            int[] cell = cells.poll();
            grid.get(cell[0]).set(cell[1], String.valueOf(node.val));
            if (cell[0] == height) {
                continue;
            }
            int offset = 1 << (height - cell[0] - 1);
            if (node.left != null) {
                nodes.add(node.left);
                cells.add(new int[] {cell[0] + 1, cell[1] - offset});
            }
            if (node.right != null) {
                nodes.add(node.right);
                cells.add(new int[] {cell[0] + 1, cell[1] + offset});
            }
        }
        return grid;
    }
}
