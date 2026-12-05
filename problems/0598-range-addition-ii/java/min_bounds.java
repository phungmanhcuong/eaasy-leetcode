class Solution {
    public int maxCount(int m, int n, int[][] ops) {
        int rows = m;
        int cols = n;
        for (int[] op : ops) {
            rows = Math.min(rows, op[0]); // only the first op[0] rows receive this increment
            cols = Math.min(cols, op[1]);
        }
        return rows * cols; // the top-left block that every operation covered
    }
}
