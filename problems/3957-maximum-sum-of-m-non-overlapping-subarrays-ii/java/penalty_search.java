class Solution {
    private long[] pre;
    private int n;
    private int l;
    private int r;

    public long maximumSum(int[] nums, int m, int l, int r) {
        n = nums.length;
        this.l = l;
        this.r = r;
        pre = new long[n + 1];
        for (int i = 0; i < n; i++) {
            pre[i + 1] = pre[i] + nums[i];
        }
        long[] free = solve(0); // no penalty: {value, fewest subarrays reaching it}
        if (free[1] == 0) {
            return bestSingle(); // every subarray sum hurts: take the least bad one
        }
        if (free[1] <= m) {
            return free[0];
        }
        long lo = 0;
        long hi = 20_000_000_001L; // above any subarray sum, so no subarray is worth taking
        while (lo < hi) { // smallest penalty that uses at most m subarrays
            long mid = (lo + hi) / 2;
            if (solve(mid)[1] <= m) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return solve(lo)[0] + lo * m;
    }

    /** Best of (total - penalty * count), and the fewest subarrays that reach it. */
    private long[] solve(long penalty) {
        long[] val = new long[n + 1];
        long[] cnt = new long[n + 1];
        Deque<Integer> window = new ArrayDeque<>(); // starts t ordered by (val[t] - pre[t], fewer subarrays)
        for (int i = 1; i <= n; i++) {
            int t = i - l;
            if (t >= 0) {
                while (!window.isEmpty() && !better(window.peekLast(), t, val, cnt)) {
                    window.pollLast(); // t is at least as good and newer
                }
                window.addLast(t);
            }
            while (!window.isEmpty() && window.peekFirst() < i - r) {
                window.pollFirst();
            }
            val[i] = val[i - 1];
            cnt[i] = cnt[i - 1];
            if (!window.isEmpty()) {
                int s = window.peekFirst();
                long v = val[s] - pre[s] + pre[i] - penalty;
                long c = cnt[s] + 1;
                if (v > val[i] || (v == val[i] && c < cnt[i])) {
                    val[i] = v;
                    cnt[i] = c;
                }
            }
        }
        return new long[] {val[n], cnt[n]};
    }

    private boolean better(int a, int b, long[] val, long[] cnt) { // is start a strictly better than start b?
        long ka = val[a] - pre[a];
        long kb = val[b] - pre[b];
        return ka > kb || (ka == kb && cnt[a] < cnt[b]);
    }

    private long bestSingle() { // the largest single subarray sum with length in [l, r]
        long best = Long.MIN_VALUE;
        Deque<Integer> window = new ArrayDeque<>(); // starts with the smallest prefix sum at the front
        for (int i = 1; i <= n; i++) {
            int t = i - l;
            if (t >= 0) {
                while (!window.isEmpty() && pre[window.peekLast()] >= pre[t]) {
                    window.pollLast();
                }
                window.addLast(t);
            }
            while (!window.isEmpty() && window.peekFirst() < i - r) {
                window.pollFirst();
            }
            if (!window.isEmpty()) {
                best = Math.max(best, pre[i] - pre[window.peekFirst()]);
            }
        }
        return best;
    }
}
