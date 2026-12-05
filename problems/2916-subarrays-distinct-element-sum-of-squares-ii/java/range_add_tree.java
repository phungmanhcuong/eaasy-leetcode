class Solution {
    private static final long MOD = 1_000_000_007;
    private long[] sum; // sum of counts over a range of starts
    private long[] lazy; // amount still to add to every start in the range

    public int sumCounts(int[] nums) {
        int n = nums.length;
        sum = new long[4 * n];
        lazy = new long[4 * n];
        Map<Integer, Integer> last = new HashMap<>(); // the latest index of each value
        long squares = 0; // sum over starts of (distinct count of nums[start..right])^2
        long total = 0;
        for (int right = 0; right < n; right++) {
            int from = last.getOrDefault(nums[right], -1) + 1; // starts that did not have this value yet
            // each count c there becomes c + 1, so its square grows by 2c + 1
            long counts = query(1, 0, n - 1, from, right);
            squares = (squares + 2 * counts + (right - from + 1)) % MOD;
            add(1, 0, n - 1, from, right);
            total = (total + squares) % MOD;
            last.put(nums[right], right);
        }
        return (int) total;
    }

    private void add(int node, int lo, int hi, int l, int r) {
        if (r < lo || hi < l) {
            return;
        }
        if (l <= lo && hi <= r) {
            sum[node] += hi - lo + 1;
            lazy[node]++;
            return;
        }
        push(node, lo, hi);
        int mid = (lo + hi) / 2;
        add(2 * node, lo, mid, l, r);
        add(2 * node + 1, mid + 1, hi, l, r);
        sum[node] = sum[2 * node] + sum[2 * node + 1];
    }

    private long query(int node, int lo, int hi, int l, int r) {
        if (r < lo || hi < l) {
            return 0;
        }
        if (l <= lo && hi <= r) {
            return sum[node];
        }
        push(node, lo, hi);
        int mid = (lo + hi) / 2;
        return query(2 * node, lo, mid, l, r) + query(2 * node + 1, mid + 1, hi, l, r);
    }

    private void push(int node, int lo, int hi) {
        if (lazy[node] != 0) {
            int mid = (lo + hi) / 2;
            for (int child = 2 * node; child <= 2 * node + 1; child++) {
                int size = child == 2 * node ? mid - lo + 1 : hi - mid;
                sum[child] += lazy[node] * size;
                lazy[child] += lazy[node];
            }
            lazy[node] = 0;
        }
    }
}
