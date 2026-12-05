class Solution {
    public int maxTwoEvents(int[][] events) {
        int n = events.length;
        int[][] e = events.clone();
        Arrays.sort(e, (a, b) -> a[0] - b[0]); // by start time
        int[] bestFrom = new int[n + 1]; // the best single value among events i..n-1
        for (int i = n - 1; i >= 0; i--) {
            bestFrom[i] = Math.max(bestFrom[i + 1], e[i][2]);
        }
        int best = 0;
        for (int[] ev : e) {
            int lo = 0;
            int hi = n;
            while (lo < hi) { // the first event that starts after this one ends (end time is included)
                int mid = (lo + hi) / 2;
                if (e[mid][0] <= ev[1]) {
                    lo = mid + 1;
                } else {
                    hi = mid;
                }
            }
            best = Math.max(best, ev[2] + bestFrom[lo]); // bestFrom[n] = 0: this event alone
        }
        return best;
    }
}
