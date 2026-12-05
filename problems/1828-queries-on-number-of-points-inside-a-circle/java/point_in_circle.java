class Solution {
    public int[] countPoints(int[][] points, int[][] queries) {
        int[] res = new int[queries.length];
        for (int q = 0; q < queries.length; q++) {
            int cx = queries[q][0];
            int cy = queries[q][1];
            int r = queries[q][2];
            for (int[] p : points) {
                int dx = p[0] - cx;
                int dy = p[1] - cy;
                if (dx * dx + dy * dy <= r * r) { // on the edge counts as inside
                    res[q]++;
                }
            }
        }
        return res;
    }
}
