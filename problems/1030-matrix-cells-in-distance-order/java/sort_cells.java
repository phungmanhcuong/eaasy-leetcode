class Solution {
    public int[][] allCellsDistOrder(int rows, int cols, int rCenter, int cCenter) {
        int[][] cells = new int[rows * cols][];
        int idx = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                cells[idx++] = new int[] {r, c};
            }
        }
        Arrays.sort(cells, (a, b) -> Integer.compare(
            Math.abs(a[0] - rCenter) + Math.abs(a[1] - cCenter),
            Math.abs(b[0] - rCenter) + Math.abs(b[1] - cCenter)));
        return cells;
    }
}
