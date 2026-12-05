class Solution {
    private int n;
    private int top; // highest power of two <= n, for Fenwick descents
    private long[] byRank; // value of each rank (ranks are unique)
    private long[] all; // Fenwick sums of every value
    private int[] cnt; // Fenwick counts of the window's values
    private long[] sum; // Fenwick sums of the window's values

    public long maxSum(int[] nums, int k) {
        n = nums.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> nums[a] != nums[b] ? Integer.compare(nums[a], nums[b]) : Integer.compare(a, b));
        int[] rank = new int[n];
        byRank = new long[n];
        for (int r = 0; r < n; r++) {
            rank[order[r]] = r;
            byRank[r] = nums[order[r]];
        }
        all = new long[n + 1];
        long total = 0;
        for (int r = 0; r < n; r++) {
            total += byRank[r];
            for (int p = r + 1; p <= n; p += p & -p) {
                all[p] += byRank[r];
            }
        }
        top = Integer.highestOneBit(n);
        long best = Long.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            cnt = new int[n + 1];
            sum = new long[n + 1];
            long windowSum = 0;
            for (int j = i; j < n; j++) {
                for (int p = rank[j] + 1; p <= n; p += p & -p) { // add nums[j] to the window
                    cnt[p]++;
                    sum[p] += nums[j];
                }
                windowSum += nums[j];
                int len = j - i + 1;
                int outside = n - len;
                int lo = 0;
                int hi = Math.min(k, Math.min(len, outside));
                while (lo < hi) { // most trades where the outside number is still bigger
                    int mid = (lo + hi + 1) / 2;
                    if (smallest(mid, false)[1] < smallest(outside - mid + 1, true)[1]) {
                        lo = mid;
                    } else {
                        hi = mid - 1;
                    }
                }
                long outSum = total - windowSum;
                long gain = (outSum - smallest(outside - lo, true)[0]) - smallest(lo, false)[0];
                best = Math.max(best, windowSum + gain);
            }
        }
        return best;
    }

    /** Among window (or outside) values: {sum of the t smallest, the t-th smallest value}. */
    private long[] smallest(int t, boolean out) {
        if (t <= 0) {
            return new long[] {0, Long.MIN_VALUE};
        }
        int pos = 0;
        long acc = 0;
        for (int step = top; step > 0; step >>= 1) {
            int p = pos + step;
            if (p > n) {
                continue;
            }
            int c = out ? (p & -p) - cnt[p] : cnt[p];
            if (c < t) {
                pos = p;
                t -= c;
                acc += out ? all[p] - sum[p] : sum[p];
            }
        }
        return new long[] {acc + byRank[pos], byRank[pos]}; // rank pos is the t-th one
    }
}
