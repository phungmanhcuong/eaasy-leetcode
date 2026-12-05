class Solution {
    public long maxEarnings(int[][] meetings) {
        int n = meetings.length;
        int[][] m = meetings.clone();
        Arrays.sort(m, (a, b) -> Integer.compare(a[1], b[1])); // by end time
        long[] ends = new long[n];
        for (int i = 0; i < n; i++) {
            ends[i] = m[i][1];
        }
        long[] prefBest = new long[n]; // best open-chain value among meetings 0 .. i (in end order)
        long best = Long.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            long s = m[i][0];
            long e = m[i][1];
            long r = m[i][2];
            int k = lastEndAtMost(ends, s, i); // meetings that end by the time this one starts
            long before = k >= 0 ? prefBest[k] : Long.MIN_VALUE;
            long open = r - e; // this meeting is the first of the chain
            if (before != Long.MIN_VALUE) {
                open = Math.max(open, before + r - (e - s)); // a middle meeting: revenue minus its length
                best = Math.max(best, before + r + s); // the last meeting
            }
            best = Math.max(best, r); // just this meeting
            prefBest[i] = i > 0 ? Math.max(prefBest[i - 1], open) : open;
        }
        return best;
    }

    private int lastEndAtMost(long[] ends, long t, int limit) { // last index < limit with end <= t, or -1
        int lo = 0;
        int hi = limit;
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (ends[mid] <= t) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo - 1;
    }
}
