class Solution {
    public int maxScore(int n, int k, int[][] stayScore, int[][] travelScore) {
        int[] best = new int[n]; // top score so far ending in each city (start anywhere)
        for (int day = 0; day < k; day++) {
            int[] next = new int[n];
            for (int c = 0; c < n; c++) {
                next[c] = best[c] + stayScore[day][c]; // stay
                for (int p = 0; p < n; p++) {
                    if (p != c) {
                        next[c] = Math.max(next[c], best[p] + travelScore[p][c]); // move from p
                    }
                }
            }
            best = next;
        }
        int ans = 0;
        for (int b : best) {
            ans = Math.max(ans, b);
        }
        return ans;
    }
}
