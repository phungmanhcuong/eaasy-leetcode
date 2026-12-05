class Solution {
    public int maxValue(int[][] events, int k) {
        int n = events.length;
        int[][] e = events.clone();
        Arrays.sort(e, (a, b) -> a[0] - b[0]); // by start day
        int[] next = new int[n]; // the first event that starts after event i ends
        for (int i = 0; i < n; i++) {
            int lo = i + 1;
            int hi = n;
            while (lo < hi) {
                int mid = (lo + hi) / 2;
                if (e[mid][0] > e[i][1]) {
                    hi = mid;
                } else {
                    lo = mid + 1;
                }
            }
            next[i] = lo;
        }
        int[][] best = new int[n + 1][k + 1]; // best[i][left]: most value from events i.. with `left` picks
        for (int i = n - 1; i >= 0; i--) {
            for (int left = 1; left <= k; left++) {
                int skip = best[i + 1][left];
                int take = e[i][2] + best[next[i]][left - 1];
                best[i][left] = Math.max(skip, take);
            }
        }
        return best[0][k];
    }
}
