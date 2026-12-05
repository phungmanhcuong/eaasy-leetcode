class Solution {
    public int minDays(int n) {
        int[] best = new int[n + 1]; // fewest days for exactly v points, counting a skip after every streak
        Arrays.fill(best, Integer.MAX_VALUE);
        best[0] = 0;
        for (int v = 1; v <= n; v++) {
            for (int k = 1; k * (k + 1) / 2 <= v; k++) { // the last streak lasts k days
                int prev = best[v - k * (k + 1) / 2];
                if (prev != Integer.MAX_VALUE) {
                    best[v] = Math.min(best[v], prev + k + 1); // k days plus the skip after it
                }
            }
        }
        return best[n] - 1; // no skip is needed after the last streak
    }
}
