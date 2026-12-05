class Solution {
    private long[] cnt;
    private long[] sum;
    private int size;

    public long minOperations(int[] nums, int x, int k) {
        int n = nums.length;
        int[] vals = nums.clone();
        Arrays.sort(vals);
        size = n;
        cnt = new long[n + 1];
        sum = new long[n + 1];
        long[] cost = new long[n - x + 1]; // cost[i]: make nums[i .. i+x-1] equal
        long total = 0;
        for (int i = 0; i < n; i++) {
            add(rank(vals, nums[i]), 1, nums[i]);
            total += nums[i];
            if (i >= x) {
                add(rank(vals, nums[i - x]), -1, -nums[i - x]); // slide the window
                total -= nums[i - x];
            }
            if (i >= x - 1) {
                int r = kth((x + 1) / 2); // rank of the median
                long med = vals[r - 1];
                long lowCnt = prefix(cnt, r);
                long lowSum = prefix(sum, r);
                cost[i - x + 1] = med * lowCnt - lowSum + (total - lowSum) - med * (x - lowCnt);
            }
        }
        final long inf = Long.MAX_VALUE / 4;
        long[] prev = new long[n + 1]; // 0 windows cost nothing
        for (int j = 1; j <= k; j++) {
            long[] cur = new long[n + 1];
            Arrays.fill(cur, inf);
            for (int i = j * x; i <= n; i++) {
                long take = prev[i - x] < inf ? prev[i - x] + cost[i - x] : inf; // last window ends at i
                cur[i] = Math.min(cur[i - 1], take);
            }
            prev = cur;
        }
        return prev[n];
    }

    private int rank(int[] vals, int v) { // 1-based position of the first copy of v
        int lo = 0;
        int hi = vals.length;
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (vals[mid] < v) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo + 1;
    }

    private void add(int i, long c, long s) {
        for (; i <= size; i += i & -i) {
            cnt[i] += c;
            sum[i] += s;
        }
    }

    private long prefix(long[] tree, int i) {
        long r = 0;
        for (; i > 0; i -= i & -i) {
            r += tree[i];
        }
        return r;
    }

    private int kth(long k) { // smallest rank whose prefix count reaches k
        int pos = 0;
        for (int step = Integer.highestOneBit(size); step > 0; step >>= 1) {
            if (pos + step <= size && cnt[pos + step] < k) {
                pos += step;
                k -= cnt[pos];
            }
        }
        return pos + 1;
    }
}
