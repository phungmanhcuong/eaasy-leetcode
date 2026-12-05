class Solution {
    public long maxTaxiEarnings(int n, int[][] rides) {
        List<List<int[]>> endingAt = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            endingAt.add(new ArrayList<>());
        }
        for (int[] r : rides) {
            endingAt.get(r[1]).add(r);
        }
        long[] best = new long[n + 1]; // best[p]: most money earned on reaching point p
        for (int p = 2; p <= n; p++) {
            best[p] = best[p - 1]; // drive on without a passenger here
            for (int[] r : endingAt.get(p)) {
                best[p] = Math.max(best[p], best[r[0]] + r[1] - r[0] + r[2]); // finish this ride at p
            }
        }
        return best[n];
    }
}
