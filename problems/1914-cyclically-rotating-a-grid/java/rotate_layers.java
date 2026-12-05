class Solution {
    public int[][] rotateGrid(int[][] grid, int k) {
        int m = grid.length;
        int n = grid[0].length;
        for (int layer = 0; layer < Math.min(m, n) / 2; layer++) {
            List<int[]> cells = new ArrayList<>(); // the layer's cells, going around counter-clockwise
            int top = layer;
            int left = layer;
            int bottom = m - 1 - layer;
            int right = n - 1 - layer;
            for (int r = top; r < bottom; r++) {
                cells.add(new int[] {r, left}); // down the left side
            }
            for (int c = left; c < right; c++) {
                cells.add(new int[] {bottom, c}); // along the bottom
            }
            for (int r = bottom; r > top; r--) {
                cells.add(new int[] {r, right}); // up the right side
            }
            for (int c = right; c > left; c--) {
                cells.add(new int[] {top, c}); // back along the top
            }
            int len = cells.size();
            int[] values = new int[len];
            for (int i = 0; i < len; i++) {
                values[i] = grid[cells.get(i)[0]][cells.get(i)[1]];
            }
            int shift = k % len;
            for (int i = 0; i < len; i++) {
                int[] cell = cells.get((i + shift) % len); // each value moves `shift` steps counter-clockwise
                grid[cell[0]][cell[1]] = values[i];
            }
        }
        return grid;
    }
}
