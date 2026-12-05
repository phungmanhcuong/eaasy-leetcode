class Solution {
    public int[] maxPoints(int[][] grid, int[] queries) {
        int m = grid.length;
        int n = grid[0].length;
        Integer[] order = new Integer[queries.length];
        for (int i = 0; i < order.length; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> queries[a] - queries[b]); // small queries first
        PriorityQueue<int[]> border = new PriorityQueue<>((a, b) -> a[0] - b[0]); // {value, row, col}
        boolean[][] seen = new boolean[m][n];
        border.add(new int[] {grid[0][0], 0, 0});
        seen[0][0] = true;
        int taken = 0;
        int[] res = new int[queries.length];
        int[][] steps = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for (int qi : order) {
            while (!border.isEmpty() && border.peek()[0] < queries[qi]) {
                int[] cur = border.poll(); // this cell scores for this query and every bigger one
                taken++;
                for (int[] s : steps) {
                    int r = cur[1] + s[0];
                    int c = cur[2] + s[1];
                    if (r >= 0 && r < m && c >= 0 && c < n && !seen[r][c]) {
                        seen[r][c] = true;
                        border.add(new int[] {grid[r][c], r, c});
                    }
                }
            }
            res[qi] = taken;
        }
        return res;
    }
}
