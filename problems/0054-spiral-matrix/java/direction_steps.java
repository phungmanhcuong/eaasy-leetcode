class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int[][] dirs = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}}; // right, down, left, up
        // cells still to walk horizontally and vertically; the walk starts just left of the grid
        int[] steps = {matrix[0].length, matrix.length - 1};
        List<Integer> res = new ArrayList<>();
        int r = 0;
        int c = -1;
        int d = 0;
        while (steps[d % 2] > 0) {
            for (int k = 0; k < steps[d % 2]; k++) {
                r += dirs[d][0];
                c += dirs[d][1];
                res.add(matrix[r][c]);
            }
            steps[d % 2]--; // the next run in this orientation is one shorter
            d = (d + 1) % 4; // turn right
        }
        return res;
    }
}
