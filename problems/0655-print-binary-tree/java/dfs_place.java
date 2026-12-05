class Solution {
    public List<List<String>> printTree(TreeNode root) {
        int height = height(root); // edges on the longest path from the root
        int cols = (1 << (height + 1)) - 1;
        List<List<String>> grid = new ArrayList<>();
        for (int r = 0; r <= height; r++) {
            grid.add(new ArrayList<>(Collections.nCopies(cols, "")));
        }
        place(root, 0, (cols - 1) / 2, height, grid);
        return grid;
    }

    private int height(TreeNode node) {
        return node == null ? -1 : 1 + Math.max(height(node.left), height(node.right));
    }

    private void place(TreeNode node, int row, int col, int height, List<List<String>> grid) {
        if (node == null) {
            return;
        }
        grid.get(row).set(col, String.valueOf(node.val));
        if (row == height) {
            return; // the last row has no children
        }
        int offset = 1 << (height - row - 1); // half of this node's column range, halving on every level
        place(node.left, row + 1, col - offset, height, grid);
        place(node.right, row + 1, col + offset, height, grid);
    }
}
