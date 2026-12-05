class Solution {
    private int[] left;
    private int[] right;
    private int[] cnt;
    private long[] sum;
    private int nodes;
    private long[] vals;

    public long[] minOperations(int[] nums, int k, int[][] queries) {
        int n = nums.length;
        long[] q = new long[n]; // the number of k-steps in each number
        int[] badBefore = new int[n + 1]; // count of places where the remainder changes
        long[] qSum = new long[n + 1];
        for (int i = 0; i < n; i++) {
            q[i] = nums[i] / k;
            qSum[i + 1] = qSum[i] + q[i];
            badBefore[i + 1] = badBefore[i] + (i > 0 && nums[i] % k != nums[i - 1] % k ? 1 : 0);
        }
        vals = Arrays.stream(q).distinct().sorted().toArray();
        int m = vals.length;
        int cap = (n + 1) * 20 + 10;
        left = new int[cap];
        right = new int[cap];
        cnt = new int[cap];
        sum = new long[cap];
        nodes = 1; // node 0 is the empty tree
        int[] root = new int[n + 1]; // root[i]: tree holding q[0 .. i-1]
        for (int i = 0; i < n; i++) {
            root[i + 1] = insert(root[i], 0, m - 1, Arrays.binarySearch(vals, q[i]));
        }
        long[] res = new long[queries.length];
        for (int t = 0; t < queries.length; t++) {
            int l = queries[t][0];
            int r = queries[t][1];
            if (badBefore[r + 1] - badBefore[l + 1] > 0) {
                res[t] = -1; // two remainders differ: steps of k can never meet
                continue;
            }
            int len = r - l + 1;
            int medIdx = kth(root[r + 1], root[l], 0, m - 1, (len + 1) / 2); // the median q
            long med = vals[medIdx];
            long[] low = countSum(root[r + 1], root[l], 0, m - 1, medIdx); // values <= median
            long total = qSum[r + 1] - qSum[l];
            res[t] = med * low[0] - low[1] + (total - low[1]) - med * (len - low[0]);
        }
        return res;
    }

    private int insert(int prev, int lo, int hi, int pos) {
        int cur = nodes++;
        left[cur] = left[prev];
        right[cur] = right[prev];
        cnt[cur] = cnt[prev] + 1;
        sum[cur] = sum[prev] + vals[pos];
        if (lo < hi) {
            int mid = (lo + hi) / 2;
            if (pos <= mid) {
                left[cur] = insert(left[prev], lo, mid, pos);
            } else {
                right[cur] = insert(right[prev], mid + 1, hi, pos);
            }
        }
        return cur;
    }

    /** Index of the k-th smallest value in (version a) minus (version b). */
    private int kth(int a, int b, int lo, int hi, int k) {
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            int inLeft = cnt[left[a]] - cnt[left[b]];
            if (k <= inLeft) {
                a = left[a];
                b = left[b];
                hi = mid;
            } else {
                k -= inLeft;
                a = right[a];
                b = right[b];
                lo = mid + 1;
            }
        }
        return lo;
    }

    /** {count, sum} of values with index <= pos in (version a) minus (version b). */
    private long[] countSum(int a, int b, int lo, int hi, int pos) {
        long c = 0;
        long s = 0;
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (pos <= mid) {
                a = left[a];
                b = left[b];
                hi = mid;
            } else {
                c += cnt[left[a]] - cnt[left[b]]; // the whole left half counts
                s += sum[left[a]] - sum[left[b]];
                a = right[a];
                b = right[b];
                lo = mid + 1;
            }
        }
        c += cnt[a] - cnt[b];
        s += sum[a] - sum[b];
        return new long[] {c, s};
    }
}
