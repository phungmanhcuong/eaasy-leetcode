class Solution {
    public int largestOverlap(int[][] img1, int[][] img2) {
        int n = img1.length;
        int best = 0;
        for (int dr = -(n - 1); dr <= n - 1; dr++) {
            for (int dc = -(n - 1); dc <= n - 1; dc++) {
                int overlap = 0;
                for (int r = Math.max(0, -dr); r < Math.min(n, n - dr); r++) {
                    for (int c = Math.max(0, -dc); c < Math.min(n, n - dc); c++) {
                        overlap += img1[r][c] & img2[r + dr][c + dc]; // img1 moved by (dr, dc)
                    }
                }
                best = Math.max(best, overlap);
            }
        }
        return best;
    }
}
