class Solution {
    public boolean validSquare(int[] p1, int[] p2, int[] p3, int[] p4) {
        int[][] p = {p1, p2, p3, p4};
        long[] d = new long[6]; // squared distances between all pairs
        int k = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = i + 1; j < 4; j++) {
                long dx = p[i][0] - p[j][0];
                long dy = p[i][1] - p[j][1];
                d[k++] = dx * dx + dy * dy;
            }
        }
        Arrays.sort(d);
        // four equal sides (not zero), then two equal diagonals
        return d[0] > 0 && d[0] == d[1] && d[1] == d[2] && d[2] == d[3] && d[4] == d[5];
    }
}
