class Solution {
    public int[] kWeakestRows(int[][] mat, int k) {
        int m = mat.length;
        int[] soldiers = new int[m];
        for (int r = 0; r < m; r++) {
            int lo = 0;
            int hi = mat[r].length; // soldiers (1s) come first: find the first 0
            while (lo < hi) {
                int mid = (lo + hi) >>> 1;
                if (mat[r][mid] == 1) {
                    lo = mid + 1;
                } else {
                    hi = mid;
                }
            }
            soldiers[r] = lo;
        }
        Integer[] rows = new Integer[m];
        for (int r = 0; r < m; r++) {
            rows[r] = r;
        }
        Arrays.sort(rows, (a, b) -> soldiers[a] != soldiers[b] ? soldiers[a] - soldiers[b] : a - b);
        int[] res = new int[k];
        for (int i = 0; i < k; i++) {
            res[i] = rows[i];
        }
        return res;
    }
}
