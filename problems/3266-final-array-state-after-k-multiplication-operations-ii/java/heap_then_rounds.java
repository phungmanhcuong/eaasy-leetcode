class Solution {
    private static final long MOD = 1_000_000_007;

    public int[] getFinalState(int[] nums, int k, int multiplier) {
        int n = nums.length;
        if (multiplier == 1) {
            return nums.clone(); // nothing ever changes
        }
        long[] a = new long[n];
        long max = 0;
        for (int i = 0; i < n; i++) {
            a[i] = nums[i];
            max = Math.max(max, a[i]);
        }
        PriorityQueue<Integer> heap = new PriorityQueue<>((x, y) -> a[x] != a[y] ? Long.compare(a[x], a[y]) : x - y);
        for (int i = 0; i < n; i++) {
            heap.add(i);
        }
        // phase 1: until even the smallest number would pass the largest after one more multiplication
        while (k > 0 && a[heap.peek()] * multiplier <= max) {
            int i = heap.poll();
            a[i] *= multiplier;
            heap.add(i);
            k--;
        }
        // phase 2: the order no longer changes; operations go round the numbers
        int[] res = new int[n];
        long rounds = k / n;
        int extra = k % n;
        for (int t = 0; t < n; t++) {
            int i = heap.poll(); // the current order, smallest first
            long times = rounds + (t < extra ? 1 : 0);
            res[i] = (int) (a[i] % MOD * pow(multiplier, times) % MOD);
        }
        return res;
    }

    private long pow(long b, long e) {
        long r = 1;
        b %= MOD;
        while (e > 0) {
            if ((e & 1) == 1) {
                r = r * b % MOD;
            }
            b = b * b % MOD;
            e >>= 1;
        }
        return r;
    }
}
