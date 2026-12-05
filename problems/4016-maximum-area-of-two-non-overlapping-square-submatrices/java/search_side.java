class Solution {
    public int maxArea(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int[][] best = new int[m][n]; // largest all-ones square with bottom-right corner here
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (mat[r][c] == 1) {
                    best[r][c] = 1;
                    if (r > 0 && c > 0) {
                        best[r][c] += Math.min(best[r - 1][c - 1], Math.min(best[r - 1][c], best[r][c - 1]));
                    }
                }
            }
        }
        int lo = 0;
        int hi = Math.min(m, n);
        while (lo < hi) {
            int mid = (lo + hi + 1) / 2;
            if (twoFit(best, mid)) {
                lo = mid;
            } else {
                hi = mid - 1;
            }
        }
        return lo * lo;
    }

    /** Can two side-k squares sit apart? Their corners must differ by at least k rows or k columns. */
    private boolean twoFit(int[][] best, int k) {
        int minR = Integer.MAX_VALUE;
        int maxR = -1;
        int minC = Integer.MAX_VALUE;
        int maxC = -1;
        for (int r = 0; r < best.length; r++) {
            for (int c = 0; c < best[0].length; c++) {
                if (best[r][c] >= k) {
                    minR = Math.min(minR, r);
                    maxR = Math.max(maxR, r);
                    minC = Math.min(minC, c);
                    maxC = Math.max(maxC, c);
                }
            }
        }
        return maxR >= 0 && (maxR - minR >= k || maxC - minC >= k);
    }
}
