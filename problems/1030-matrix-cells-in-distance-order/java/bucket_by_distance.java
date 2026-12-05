class Solution {
    public int[][] allCellsDistOrder(int rows, int cols, int rCenter, int cCenter) {
        // the largest possible distance is to one of the corners: below rows + cols
        List<List<int[]>> buckets = new ArrayList<>();
        for (int d = 0; d < rows + cols; d++) {
            buckets.add(new ArrayList<>());
        }
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                buckets.get(Math.abs(r - rCenter) + Math.abs(c - cCenter)).add(new int[] {r, c});
            }
        }
        int[][] res = new int[rows * cols][];
        int idx = 0;
        for (List<int[]> bucket : buckets) {
            for (int[] cell : bucket) {
                res[idx++] = cell;
            }
        }
        return res;
    }
}
