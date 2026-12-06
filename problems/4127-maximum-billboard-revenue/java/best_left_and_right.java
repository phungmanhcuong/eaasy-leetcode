class Solution {
    public long maxRevenue(int[] positions, int[] revenue, int gap, int boost) {
        int n = positions.length;
        long[] pre = new long[n + 1]; // pre[i] = best using cities 0 .. i - 1
        for (int i = 0; i < n; i++) {
            int j = lastAtMost(positions, positions[i] - (long) gap); // nearest allowed city before i
            pre[i + 1] = Math.max(pre[i], revenue[i] + pre[j + 1]);
        }
        long[] suf = new long[n + 1]; // suf[i] = best using cities i .. n - 1
        for (int i = n - 1; i >= 0; i--) {
            int j = firstAtLeast(positions, positions[i] + (long) gap); // nearest allowed city after i
            suf[i] = Math.max(suf[i + 1], revenue[i] + suf[j]);
        }
        long best = pre[n]; // no digital board
        for (int d = 0; d < n; d++) {
            int left = lastAtMost(positions, positions[d] - 2L * gap);
            int right = firstAtLeast(positions, positions[d] + 2L * gap);
            best = Math.max(best, (long) boost * revenue[d] + pre[left + 1] + suf[right]); // far sides never clash
        }
        return best;
    }

    private int lastAtMost(int[] p, long x) { // last index with p <= x, or -1
        int lo = 0;
        int hi = p.length;
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (p[mid] <= x) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo - 1;
    }

    private int firstAtLeast(int[] p, long x) { // first index with p >= x, or p.length
        int lo = 0;
        int hi = p.length;
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (p[mid] < x) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo;
    }
}
