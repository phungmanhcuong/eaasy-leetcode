class Solution {
    public boolean findRotation(int[][] mat, int[][] target) {
        int n = mat.length;
        int[][] cur = mat;
        for (int turn = 0; turn < 4; turn++) {
            if (Arrays.deepEquals(cur, target)) {
                return true;
            }
            int[][] next = new int[n][n];
            for (int r = 0; r < n; r++) {
                for (int c = 0; c < n; c++) {
                    next[c][n - 1 - r] = cur[r][c]; // 90 degrees clockwise
                }
            }
            cur = next;
        }
        return false;
    }
}
