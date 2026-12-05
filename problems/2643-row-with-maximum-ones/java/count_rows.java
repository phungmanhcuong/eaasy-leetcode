class Solution {
    public int[] rowAndMaximumOnes(int[][] mat) {
        int bestRow = 0;
        int best = -1;
        for (int r = 0; r < mat.length; r++) {
            int ones = 0;
            for (int x : mat[r]) {
                ones += x;
            }
            if (ones > best) { // strictly more: ties keep the earlier row
                best = ones;
                bestRow = r;
            }
        }
        return new int[] {bestRow, best};
    }
}
