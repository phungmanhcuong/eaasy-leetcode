class Solution {
    public int digArtifacts(int n, int[][] artifacts, int[][] dig) {
        boolean[][] dug = new boolean[n][n];
        for (int[] d : dig) {
            dug[d[0]][d[1]] = true;
        }
        int count = 0;
        for (int[] a : artifacts) {
            boolean all = true;
            for (int r = a[0]; r <= a[2] && all; r++) {
                for (int c = a[1]; c <= a[3] && all; c++) {
                    all = dug[r][c]; // every covered cell must be dug
                }
            }
            if (all) {
                count++;
            }
        }
        return count;
    }
}
